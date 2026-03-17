package cucupro.cucumber;

import io.cucumber.java.en.*;

import static org.assertj.core.api.Assertions.assertThat;

public class StepDefinitions {


@Given("I want to write a step with precondition")
public void i_want_to_write_a_step_with_precondition() {
   System.out.println("pre conditions");
}

@And("some other precondition")
public void some_other_precondition() {
	System.out.println(" other pre conditions");
}

@When("I complete action")
public void i_complete_action() {
	System.out.println(" complete actio");
}

@And("some other action")
public void some_other_action() {
	System.out.println(" other action");
}

@And("yet another action")
public void yet_another_action() {
	System.out.println(" yet action");
}

@Then("I validate the outcomes")
public void i_validate_the_outcomes() {
	System.out.println(" validate ");
	System.out.println(" validate ");

	System.out.println(" validate ");

	System.out.println(" validate ");

}

@And("check more outcomes")
public void check_more_outcomes() {
	System.out.println(" more customers");
}
}
