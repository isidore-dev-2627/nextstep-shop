package nextstep.acceptance.steps;

import io.cucumber.java.en.Then;
import io.restassured.response.ExtractableResponse;
import io.restassured.response.Response;
import nextstep.acceptance.support.PointApi;
import nextstep.acceptance.support.ScenarioContext;

import static org.assertj.core.api.Assertions.assertThat;

public class PointSteps {

    private final ScenarioContext context;

    public PointSteps(ScenarioContext context) {
        this.context = context;
    }

    @Then("적립 포인트는 {int}포인트이다")
    public void 적립_포인트(int 적립_포인트) {
        assertThat(context.response.statusCode()).as("주문 응답").isEqualTo(200);
        assertThat(context.response.jsonPath().getInt("earnedPoint")).as("적립 포인트").isEqualTo(적립_포인트);
    }

    @Then("{string}의 보유 포인트를 조회하면 {int}포인트이다")
    public void 보유_포인트(String 회원, int 보유_포인트) {
        ExtractableResponse<Response> response = PointApi.보유_포인트를_조회한다(context.회원(회원));
        assertThat(response.statusCode()).as("포인트 조회 응답").isEqualTo(200);
        assertThat(response.jsonPath().getInt("point")).as("\"" + 회원 + "\"의 보유 포인트").isEqualTo(보유_포인트);
    }
}
