package com.crypto.config;

import com.crypto.entity.Article;
import com.crypto.entity.ArticleTranslation;
import com.crypto.entity.Category;
import com.crypto.entity.Coin;
import com.crypto.entity.CoinPrice;
import com.crypto.repository.ArticleRepository;
import com.crypto.repository.CategoryRepository;
import com.crypto.repository.CoinRepository;
import com.crypto.repository.PriceHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

        private final CoinRepository coinRepository;
        private final ArticleRepository articleRepository;
        private final CategoryRepository categoryRepository;
        private final PriceHistoryRepository priceHistoryRepository;

        @Override
        @Transactional
        public void run(String... args) throws Exception {
                // Clear old data to ensure fresh seed
                articleRepository.deleteAll();
                articleRepository.flush();

                priceHistoryRepository.deleteAll();
                priceHistoryRepository.flush();

                coinRepository.deleteAll();
                coinRepository.flush();

                categoryRepository.deleteAll();
                categoryRepository.flush();

                seedData();
        }

        private void seedData() {
                // 1. Categories
                Category market = Category.builder().code("market").build();
                Category analysis = Category.builder().code("analysis").build();
                Category tech = Category.builder().code("tech").build();
                Category event = Category.builder().code("event").build();

                List<Category> categories = categoryRepository.saveAll(Arrays.asList(market, analysis, tech, event));

                market = categories.get(0);
                analysis = categories.get(1);
                tech = categories.get(2);
                event = categories.get(3);

                // 2. Coins & Prices
                createCoin("BTC", "Bitcoin", "bitcoin", "bitcoin", new BigDecimal("43250.00"), 2.5);
                createCoin("ETH", "Ethereum", "ethereum", "ethereum", new BigDecimal("2250.00"), 1.8);
                createCoin("SOL", "Solana", "solana", "solana", new BigDecimal("98.50"), 5.2);
                createCoin("BNB", "Binance Coin", "binancecoin", "binancecoin", new BigDecimal("305.20"), -0.5);
                createCoin("XRP", "Ripple", "ripple", "ripple", new BigDecimal("0.55"), 0.2);
                createCoin("ADA", "Cardano", "cardano", "cardano", new BigDecimal("0.45"), -1.2);
                createCoin("DOT", "Polkadot", "polkadot", "polkadot", new BigDecimal("6.80"), 0.5);
                createCoin("AVAX", "Avalanche", "avalanche-2", "avalanche-2", new BigDecimal("35.20"), 3.1);
                createCoin("LINK", "Chainlink", "chainlink", "chainlink", new BigDecimal("18.50"), 2.2);
                createCoin("MATIC", "Polygon", "matic-network", "matic-network", new BigDecimal("0.75"), -0.8);

                // 3. Articles with Translations
                // Hero
                createArticle(
                                "federal-reserve-interest-rate-decision-impact-on-crypto",
                                "https://images.unsplash.com/photo-1621504450168-38f647319a27?q=80&w=2940&auto=format&fit=crop",
                                analysis,
                                "Federal Reserve Interest Rate Decision Impact on Crypto",
                                "Why Bitcoin is reacting differently than Gold following the latest FOMC meeting and what it means for your portfolio volatility in Q3.",
                                "Tác động của Quyết định Lãi suất Cục Dự trữ Liên bang đối với Tiền điện tử",
                                "Tại sao Bitcoin lại phản ứng khác với Vàng sau cuộc họp FOMC mới nhất và điều đó có ý nghĩa gì đối với sự biến động danh mục đầu tư của bạn trong Quý 3.");

                // Market
                createArticle(
                                "blackrock-bitcoin-etf-record-inflows",
                                "https://images.unsplash.com/photo-1518546305927-5a555bb7020d?q=80&w=2938&auto=format&fit=crop",
                                market,
                                "BlackRock's Bitcoin ETF sees record inflows",
                                "Institutional demand continues to surge as BTC price stabilizes above $43k support levels.",
                                "ETF Bitcoin của BlackRock chứng kiến dòng vốn kỷ lục",
                                "Nhu cầu từ các tổ chức tiếp tục tăng vọt khi giá BTC ổn định trên mức hỗ trợ $43k.");

                createArticle(
                                "crypto-market-recap-january-2024",
                                "https://images.unsplash.com/photo-1518544831976-3e75a76746a5?q=80&w=2940&auto=format&fit=crop",
                                market,
                                "Crypto Market Recap: January 2024",
                                "A comprehensive look at the regulatory shifts and market performance in the first month of the year.",
                                "Tổng kết thị trường Tiền điện tử: Tháng 1 năm 2024",
                                "Một cái nhìn toàn diện về các thay đổi quy định và hiệu suất thị trường trong tháng đầu tiên của năm.");

                // Tech
                createArticle(
                                "ethereum-dencun-upgrade-what-to-expect",
                                "https://images.unsplash.com/photo-1622630998477-20aa696fab05?q=80&w=2946&auto=format&fit=crop",
                                tech,
                                "Ethereum Dencun Upgrade: What to Expect",
                                "Proto-danksharding is coming. Here's how it will significantly reduce Layer 2 transaction fees.",
                                "Nâng cấp Ethereum Dencun: Những Điều Cần Mong Đợi",
                                "Proto-danksharding đang đến. Đây là cách nó sẽ giảm đáng kể phí giao dịch Layer 2.");

                createArticle(
                                "zero-knowledge-proofs-the-future-of-privacy",
                                "https://images.unsplash.com/photo-1639762681485-074b7f938ba0?q=80&w=2832&auto=format&fit=crop",
                                tech,
                                "Zero-Knowledge Proofs: The Future of Privacy",
                                "How ZK-rollups are set to transform blockchain scalability and user privacy in the coming years.",
                                "Bằng chứng không kiến thức: Tương lai của sự riêng tư",
                                "Cách ZK-rollups sẽ biến đổi khả năng mở rộng blockchain và sự riêng tư của người dùng trong những năm tới.");

                // Event
                createArticle(
                                "solana-breakpoint-2024-key-announcements",
                                "https://images.unsplash.com/photo-1642104704074-907c0698b98d?q=80&w=2832&auto=format&fit=crop",
                                event,
                                "Solana Breakpoint 2024: Key Announcements",
                                "Everything you need to know about the major protocol upgrades and partnerships revealed at this year's conference in Singapore.",
                                "Solana Breakpoint 2024: Những Thông Báo Chính",
                                "Mọi thứ bạn cần biết về các bản nâng cấp giao thức lớn và quan hệ đối tác được tiết lộ tại hội nghị năm nay ở Singapore.");

                createArticle(
                                "bitcoin-halving-2024-countdown",
                                "https://images.unsplash.com/photo-1516245834210-c4c142787335?q=80&w=2938&auto=format&fit=crop",
                                event,
                                "Bitcoin Halving 2024: The Countdown Begins",
                                "Analyzing historical price patterns and what the upcoming halving means for miners and investors.",
                                "Bitcoin Halving 2024: Cuộc đếm ngược bắt đầu",
                                "Phân tích các mô hình giá lịch sử và ý nghĩa của đợt halving sắp tới đối với thợ đào và nhà đầu tư.");

                // Analysis
                createArticle(
                                "stablecoin-war-usdt-vs-usdc-market-share",
                                "https://images.unsplash.com/photo-1620325867502-221cfb5fb5f4?q=80&w=2940&auto=format&fit=crop",
                                analysis,
                                "Stablecoin War: USDT vs USDC Market Share",
                                "Deep dive into the liquidity profiles and adoption rates of the two largest stablecoins in the market.",
                                "Cuộc chiến Stablecoin: Thị phần USDT vs USDC",
                                "Tìm hiểu sâu về hồ sơ thanh khoản và tỷ lệ chấp nhận của hai loại stablecoin lớn nhất thị trường.");
        }

        private void createCoin(String symbol, String name, String slug, String coingeckoId, BigDecimal price,
                        double change) {
                Coin coin = Coin.builder()
                                .symbol(symbol)
                                .name(name)
                                .slug(slug)
                                .coingeckoId(coingeckoId)
                                .logoUrl("https://assets.coingecko.com/coins/images/1/large/" + slug + ".png")
                                .build();

                CoinPrice priceData = CoinPrice.builder()
                                .priceUsd(price)
                                .priceVnd(price.multiply(new BigDecimal(25000)))
                                .change24h(change)
                                .marketCap(price.multiply(new BigDecimal(1000000)))
                                .volume24h(price.multiply(new BigDecimal(50000)))
                                .coin(coin)
                                .build();

                coin.setCurrentPrice(priceData);
                coinRepository.save(coin);
        }

        private void createArticle(String slug, String thumbnail, Category category,
                        String titleEn, String summaryEn,
                        String titleVi, String summaryVi) {
                Article article = Article.builder()
                                .slug(slug)
                                .thumbnailUrl(thumbnail)
                                .category(category)
                                .status(Article.Status.PUBLISHED)
                                .publishedAt(LocalDateTime.now().minusHours(2))
                                .build();

                ArticleTranslation en = ArticleTranslation.builder()
                                .article(article)
                                .language("en")
                                .title(titleEn)
                                .content(summaryEn) // Using summary as content for now
                                .build();

                ArticleTranslation vi = ArticleTranslation.builder()
                                .article(article)
                                .language("vi")
                                .title(titleVi)
                                .content(summaryVi)
                                .build();

                article.addTranslation(en);
                article.addTranslation(vi);

                articleRepository.save(article);
        }
}
