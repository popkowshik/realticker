package com.example.realticker;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
public class StockController {

    private final AIService aiService;

    public StockController(AIService aiService) {
        this.aiService = aiService;
    }

    // ✅ TOP 10 STOCKS
    @GetMapping("/api/stocks/top10")
    public List<Map<String, Object>> getTopStocks() {

        List<Map<String, Object>> stocks = new ArrayList<>();

        stocks.add(createStock("AAPL","Apple Inc",185.4,1.2,78000000));
        stocks.add(createStock("MSFT","Microsoft",412.3,0.8,45000000));
        stocks.add(createStock("GOOGL","Google",140.2,-0.5,32000000));
        stocks.add(createStock("AMZN","Amazon",135.6,0.3,29000000));
        stocks.add(createStock("TSLA","Tesla",210.7,2.1,50000000));
        stocks.add(createStock("META","Meta",310.5,-1.2,27000000));
        stocks.add(createStock("NFLX","Netflix",420.1,1.5,15000000));
        stocks.add(createStock("NVDA","Nvidia",900.4,3.2,60000000));
        stocks.add(createStock("INTC","Intel",35.2,-0.7,20000000));
        stocks.add(createStock("AMD","AMD",120.3,1.1,25000000));

        return stocks;
    }

    // ✅ HISTORY API
    @GetMapping("/api/stocks/{ticker}/history")
    public List<Double> getHistory(@PathVariable String ticker) {

        Map<String, List<Double>> data = new HashMap<>();

        data.put("AAPL", Arrays.asList(150.0,152.0,151.0,153.0,155.0,157.0,156.0,158.0,160.0,162.0,161.0,163.0,165.0,167.0,168.0,170.0,172.0,174.0,176.0,178.0));
        data.put("MSFT", Arrays.asList(410.0,408.0,405.0,402.0,400.0,398.0,395.0,392.0,390.0,388.0,385.0,382.0,380.0,378.0,375.0,372.0,370.0,368.0,365.0,362.0));
        data.put("TSLA", Arrays.asList(200.0,220.0,180.0,230.0,170.0,210.0,190.0,240.0,160.0,250.0,180.0,260.0,170.0,270.0,160.0,280.0,150.0,290.0,140.0,300.0));
        data.put("GOOGL", Arrays.asList(140.0,142.0,141.0,143.0,142.0,141.5,142.5,141.8,142.2,141.9,142.1,141.7,142.3,141.6,142.0,141.8,142.2,141.9,142.1,142.0));
        data.put("AMZN", Arrays.asList(130.0,132.0,135.0,138.0,140.0,142.0,141.0,143.0,145.0,147.0,149.0,148.0,150.0,152.0,155.0,157.0,159.0,160.0,162.0,165.0));
        data.put("META", Arrays.asList(320.0,315.0,310.0,305.0,300.0,295.0,290.0,285.0,280.0,275.0,270.0,268.0,265.0,260.0,255.0,250.0,248.0,245.0,240.0,235.0));
        data.put("NFLX", Arrays.asList(400.0,405.0,410.0,415.0,420.0,425.0,430.0,435.0,440.0,445.0,450.0,455.0,460.0,465.0,470.0,475.0,480.0,485.0,490.0,495.0));
        data.put("NVDA", Arrays.asList(800.0,820.0,850.0,870.0,890.0,910.0,930.0,950.0,970.0,990.0,1010.0,1030.0,1050.0,1070.0,1090.0,1110.0,1130.0,1150.0,1170.0,1190.0));
        data.put("INTC", Arrays.asList(40.0,39.0,38.0,37.0,36.0,35.0,34.0,33.0,32.0,31.0,30.0,29.0,28.0,27.0,26.0,25.0,24.0,23.0,22.0,21.0));
        data.put("AMD", Arrays.asList(110.0,112.0,115.0,118.0,120.0,122.0,121.0,123.0,125.0,127.0,129.0,128.0,130.0,132.0,135.0,137.0,139.0,140.0,142.0,145.0));

        return data.getOrDefault(ticker, Arrays.asList(100.0,102.0,101.0));
    }

    // ✅ AI API
    @PostMapping("/api/stocks/{ticker}/analyze")
    public String analyzeStock(@PathVariable String ticker) {
        List<Double> history = getHistory(ticker);
        return aiService.analyzeStock(ticker, history);
    }

    private Map<String, Object> createStock(String ticker,String company,double price,double change,long volume){
        Map<String, Object> s = new HashMap<>();
        s.put("ticker",ticker);
        s.put("companyName",company);
        s.put("price",price);
        s.put("changePercent",change);
        s.put("volume",volume);
        return s;
    }
}