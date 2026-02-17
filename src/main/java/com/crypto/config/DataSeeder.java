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

        private final org.springframework.cache.CacheManager cacheManager;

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

                // Clear Caches to ensure fresh data is served
                if (cacheManager != null) {
                        org.springframework.cache.Cache latestNewsCache = cacheManager.getCache("latestNews");
                        if (latestNewsCache != null)
                                latestNewsCache.clear();

                        org.springframework.cache.Cache topCoinsCache = cacheManager.getCache("topCoins");
                        if (topCoinsCache != null)
                                topCoinsCache.clear();

                        org.springframework.cache.Cache coinDetailCache = cacheManager.getCache("coinDetail");
                        if (coinDetailCache != null)
                                coinDetailCache.clear();

                        System.out.println("Caches cleared after seeding.");
                }
        }

        private void seedData() {
                // 1. Categories
                Category market = Category.builder().code("market").build();
                Category analysis = Category.builder().code("analysis").build();
                Category tech = Category.builder().code("tech").build();
                Category event = Category.builder().code("event").build();
                Category regulation = Category.builder().code("regulation").build();

                List<Category> categories = categoryRepository
                                .saveAll(Arrays.asList(market, analysis, tech, event, regulation));

                market = categories.get(0);
                analysis = categories.get(1);
                tech = categories.get(2);
                event = categories.get(3);
                regulation = categories.get(4);

                // 2. Coins & Prices (Expanded for Market Pulse)
                createCoin("BTC", "Bitcoin", "bitcoin", "bitcoin", new BigDecimal("52150.00"), 2.5);
                createCoin("ETH", "Ethereum", "ethereum", "ethereum", new BigDecimal("2950.00"), 4.8);
                createCoin("SOL", "Solana", "solana", "solana", new BigDecimal("112.50"), 8.2);
                createCoin("BNB", "Binance Coin", "binancecoin", "binancecoin", new BigDecimal("385.20"), -0.5);
                createCoin("XRP", "Ripple", "ripple", "ripple", new BigDecimal("0.58"), 1.2);
                createCoin("ADA", "Cardano", "cardano", "cardano", new BigDecimal("0.62"), -1.2);
                createCoin("DOT", "Polkadot", "polkadot", "polkadot", new BigDecimal("7.80"), 0.5);
                createCoin("AVAX", "Avalanche", "avalanche-2", "avalanche-2", new BigDecimal("41.20"), 5.1);
                createCoin("LINK", "Chainlink", "chainlink", "chainlink", new BigDecimal("20.50"), 3.2);
                createCoin("MATIC", "Polygon", "matic-network", "matic-network", new BigDecimal("0.95"), -0.8);
                createCoin("DOGE", "Dogecoin", "dogecoin", "dogecoin", new BigDecimal("0.085"), 12.4);
                createCoin("SHIB", "Shiba Inu", "shiba-inu", "shiba-inu", new BigDecimal("0.0000098"), -2.1);
                createCoin("UNI", "Uniswap", "uniswap", "uniswap", new BigDecimal("7.50"), 1.5);
                createCoin("LTC", "Litecoin", "litecoin", "litecoin", new BigDecimal("72.50"), 0.8);
                createCoin("ARB", "Arbitrum", "arbitrum", "arbitrum", new BigDecimal("1.85"), 6.7);

                // 3. Articles (Rich & Varied)
                // --- HERO ARTICLE (Analysis) ---
                createArticle(
                                "bitcoin-etf-flows-analyzing-impact",
                                "https://images.unsplash.com/photo-1621504450168-38f647319a27?q=80&w=600&auto=format&fit=crop",
                                analysis,
                                "Bitcoin ETF Flows: Analyzing the Long-term Impact",
                                "As institutional capital floods into spot Bitcoin ETFs, we analyze the potential supply shock and price implications for 2024.",
                                "Dòng tiền Bitcoin ETF: Phân tích Tác động Dài hạn",
                                "Khi vốn tổ chức đổ vào các quỹ ETF Bitcoin giao ngay, chúng tôi phân tích cú sốc cung tiềm năng và ý nghĩa giá cho năm 2024.");

                // --- TOP STORIES (Market) ---
                createArticle(
                                "ethereum-dencun-upgrade-final-testnet",
                                "https://images.unsplash.com/photo-1639710339857-e147564d2841?q=80&w=600&auto=format&fit=crop",
                                tech,
                                "Ethereum Dencun Upgrade Hits Final Testnet",
                                "The highly anticipated upgrade promising lower Layer 2 fees has successfully deployed on Holesky, paving the way for mainnet launch.",
                                "Nâng cấp Ethereum Dencun Đạt Testnet Cuối cùng",
                                "Bản nâng cấp được mong đợi hứa hẹn phí Layer 2 thấp hơn đã triển khai thành công trên Holesky, mở đường cho ra mắt mainnet.");

                createArticle(
                                "solana-outpaces-bnb-market-cap",
                                "https://images.unsplash.com/photo-1639405823861-90d0b9d35c1d?q=80&w=600&auto=format&fit=crop",
                                market,
                                "Solana Flips BNB to Become 4th Largest Crypto",
                                "SOL's relentless rally continues as on-chain activity hits record highs, surpassing Binance Coin in total market capitalization.",
                                "Solana Vượt qua BNB để Trở thành Tiền điện tử Lớn thứ 4",
                                "Đà tăng không ngừng của SOL tiếp tục khi hoạt động on-chain đạt mức cao kỷ lục, vượt qua Binance Coin về tổng vốn hóa thị trường.");

                createArticle(
                                "sec-delays-decision-ethereum-etf",
                                "https://images.unsplash.com/photo-1554224155-8d04cb21cd6c?q=80&w=600&auto=format&fit=crop",
                                regulation,
                                "SEC Delays Decision on Spot Ethereum ETF",
                                "The regulator has pushed back the deadline for BlackRock's application, dampening immediate hopes for an Ether ETF approval in May.",
                                "SEC Trì hoãn Quyết định về ETF Ethereum Giao ngay",
                                "Cơ quan quản lý đã lùi thời hạn cho đơn đăng ký của BlackRock, làm giảm hy vọng ngay lập tức về việc phê duyệt Ether ETF vào tháng 5.");

                createArticle(
                                "crypto-gaming-tokens-surge",
                                "https://images.unsplash.com/photo-1552820728-8b83bb6b773f?q=80&w=600&auto=format&fit=crop",
                                market,
                                "Crypto Gaming Tokens Surge Amid New Game Launches",
                                "Tokens like PIXEL and IMX are leading the charge as a new wave of high-quality Web3 games enter open beta.",
                                "Token Game Crypto Tăng vọt Giữa Các Lần Ra mắt Game Mới",
                                "Các token như PIXEL và IMX đang dẫn đầu khi một làn sóng game Web3 chất lượng cao mới bước vào bản beta mở.");

                // --- TECH & DEEP DIVE ---
                createArticle(
                                "understanding-zero-knowledge-rollups",
                                "https://images.unsplash.com/photo-1639762681485-074b7f938ba0?q=80&w=600&auto=format&fit=crop",
                                tech,
                                "Deep Dive: Understanding Zero-Knowledge Rollups vs Optimistic Rollups",
                                "A technical comparison of the two leading scaling solutions for Ethereum and why ZK might be the endgame.",
                                "Tìm hiểu sâu: ZK-Rollups vs Optimistic Rollups",
                                "So sánh kỹ thuật về hai giải pháp mở rộng quy mô hàng đầu cho Ethereum và tại sao ZK có thể là đích đến cuối cùng.");

                createArticle(
                                "cardano-plutus-v3-upgrade",
                                "https://images.unsplash.com/photo-1605792657660-596af9037e29?q=80&w=600&auto=format&fit=crop",
                                tech,
                                "Cardano Prepares for Plutus V3 Governance Upgrade",
                                "The upcoming hard fork will introduce governance mechanisms allowing ADA holders to vote on protocol parameters directly.",
                                "Cardano Chuẩn bị cho Nâng cấp Quản trị Plutus V3",
                                "Đợt hard fork sắp tới sẽ giới thiệu các cơ chế quản trị cho phép người nắm giữ ADA bỏ phiếu trực tiếp về các tham số giao thức.");

                // --- EVENTS & MORE ---
                createArticle(
                                "token-2049-dubai-recap",
                                "https://images.unsplash.com/photo-1540317580384-e5d43616b9aa?q=80&w=600&auto=format&fit=crop",
                                event,
                                "TOKEN2049 Dubai: Key Takeaways and Trends",
                                "From RWA tokenization to DePIN, here are the major narratives that dominated the conversations at this year's premier crypto event.",
                                "TOKEN2049 Dubai: Những Điểm Chính và Xu Hướng",
                                "Từ token hóa RWA đến DePIN, đây là những câu chuyện chính thống trị các cuộc trò chuyện tại sự kiện crypto hàng đầu năm nay.");

                createArticle(
                                "bitcoin-halving-miners-revenue",
                                "https://images.unsplash.com/photo-1516245834210-c4c142787335?q=80&w=600&auto=format&fit=crop",
                                analysis,
                                "Bitcoin Halving Impact on Miner Revenue",
                                "With block rewards cutting in half, small miners may be forced to capitulate while efficient giants could consolidate market share.",
                                "Tác động của Bitcoin Halving đến Doanh thu Thợ đào",
                                "Với phần thưởng khối giảm một nửa, các thợ đào nhỏ có thể buộc phải đầu hàng trong khi những gã khổng lồ hiệu quả có thể củng cố thị phần.");

                createArticle(
                                "usdt-market-cap-record-high",
                                "https://images.unsplash.com/photo-1620325867502-221cfb5fb5f4?q=80&w=600&auto=format&fit=crop",
                                market,
                                "Tether (USDT) Market Cap Hits All-Time High",
                                "The leading stablecoin's dominance grows as liquidity flees other competitors, raising questions about centralization risks.",
                                "Vốn hóa Thị trường Tether (USDT) Đạt Mức Cao Nhất Mọi Thời Đại",
                                "Sự thống trị của stablecoin hàng đầu tăng lên khi thanh khoản chạy trốn khỏi các đối thủ cạnh tranh khác, đặt ra câu hỏi về rủi ro tập trung.");
                // Note: Keeping the tether one for now as I couldn't find a better direct
                // replacement quickly, but I'll check if it works now. Actually, let's change
                // it.
                createArticle(
                                "usdt-market-cap-record-high-alt",
                                "https://images.unsplash.com/photo-1512428559083-a400aee54b03?q=80&w=600&auto=format&fit=crop",
                                market,
                                "Tether (USDT) Market Cap Hits All-Time High",
                                "The leading stablecoin's dominance grows as liquidity flees other competitors, raising questions about centralization risks.",
                                "Vốn hóa Thị trường Tether (USDT) Đạt Mức Cao Nhất Mọi Thời Đại",
                                "Sự thống trị của stablecoin hàng đầu tăng lên khi thanh khoản chạy trốn khỏi các đối thủ cạnh tranh khác, đặt ra câu hỏi về rủi ro tập trung.");

                createArticle(
                                "nft-market-resurgence-pudgy-penguins",
                                "https://images.unsplash.com/photo-1620641788421-7a1c342ea42e?q=80&w=600&auto=format&fit=crop",
                                market,
                                "NFT Market Resurgence: Pudgy Penguins Break Floor Price Records",
                                "While the broader NFT market struggles, select IP-focused collections are thriving through real-world partnerships and toys.",
                                "Sự Hồi sinh Thị trường NFT: Pudgy Penguins Phá Kỷ lục Giá Sàn",
                                "Trong khi thị trường NFT rộng lớn hơn gặp khó khăn, các bộ sưu tập tập trung vào IP chọn lọc đang phát triển mạnh nhờ các quan hệ đối tác và đồ chơi trong thế giới thực.");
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
