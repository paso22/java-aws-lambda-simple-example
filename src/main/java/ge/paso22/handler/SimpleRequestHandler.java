package ge.paso22.handler;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public class SimpleRequestHandler implements RequestHandler<String, String> {

  @Override
  public String handleRequest(String s, Context context) {
    LambdaLogger logger = context.getLogger();
    logger.log("aws lambda function invoked with - " + s);
    logger.log("JDK version = " + System.getProperty("java.version"));
    return new StringBuilder(s).reverse().toString();
  }
}
