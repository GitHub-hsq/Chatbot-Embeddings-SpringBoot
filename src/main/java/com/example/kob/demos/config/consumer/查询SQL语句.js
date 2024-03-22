// SELECT text, DOT_PRODUCT(vector, JSON_ARRAY_PACK("")) AS score
// FROM laborembeddings
// ORDER BY score DESC
// LIMIT 3;
//
// SELECT text, score
// FROM (
//     SELECT text, DOT_PRODUCT(vector, JSON_ARRAY_PACK("")) AS score
// FROM laborembeddings
// ) AS subquery
// WHERE score >= 0.3
// ORDER BY score DESC
// LIMIT 3;

// WebClient webClient = WebClient.builder()
//     .baseUrl("https://api.juheai.top")
//     .defaultHeader("Accept", "application/json")
//     .defaultHeader("Authorization", "Bearer sk-7y2Ojeb7Sm2k3Elq9a787fD32f6b4659BeD6AbFbAb94975c")
//     .defaultHeader("Content-Type", "application/json")
//     .defaultHeader("x-requested-with", "XMLHttpRequest")
//     .build();
//
// Flux<String> responseFlux = webClient.post()
//     .uri("/v1/embeddings")
//     .accept(MediaType.TEXT_EVENT_STREAM) // 设置接受流式响应
//     .bodyValue(datas)
//     .retrieve()
//     .bodyToFlux(String.class); // 使用Flux来接收流式数据
//
// // 将数据返回给前端
// responseFlux.subscribe(// 订阅，WebClient 是异步的
//     result -> System.out.println("embedding的结果: " + result), // 输出每个元素
//     Throwable::printStackTrace, // 处理错误的情况
//     () -> System.out.println("接收结束。。。") // 流完成时的操作
// );