package javal;

import java.util.ArrayList;
import java.util.List;

// these generate the equals(), hashcode(), toString() methods. This is consice, and the records are immutable
record CreateOrderRequest(
		String customerId,
		List<Object> items,
		String shippingAddress,
		String notes
) {

	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {
		private String customerId;
		private List<Object> items;
		private String shippingAddress;
		private String notes;

		public Builder customerId(String customerId) { this.customerId = customerId; return this; }
		public Builder items(List<Object> items)  { this.items = items; return this; }
		public Builder shippingAddress(String shippingAddress)      { this.shippingAddress = shippingAddress; return this; }
		public Builder notes(String notes)     { this.notes = notes; return this; }

		public CreateOrderRequest build() {
			return new CreateOrderRequest(customerId, items, shippingAddress, notes);
		}
	}
}

public class RecordClass {
	public static void main(String[] args) {
		CreateOrderRequest createOrderRequest = CreateOrderRequest.builder().customerId("1").notes("notes").items(new ArrayList<>()).shippingAddress("bvrm").build();
		System.out.println(createOrderRequest);
	}
}
