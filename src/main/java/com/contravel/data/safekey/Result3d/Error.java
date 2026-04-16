package com.contravel.data.safekey.Result3d;

public class Error {
		private String cause;
		private String explanation;
		private String field;
		private String validationType;
		public String getCause() {
			return cause;
		}
		public void setCause(String cause) {
			this.cause = cause;
		}
		public String getExplanation() {
			return explanation;
		}
		public void setExplanation(String explanation) {
			this.explanation = explanation;
		}
		public String getField() {
			return field;
		}
		public void setField(String field) {
			this.field = field;
		}
		public String getValidationType() {
			return validationType;
		}
		public void setValidationType(String validationType) {
			this.validationType = validationType;
		}
		@Override
		public String toString() {
			return "Error [cause=" + cause + ", explanation=" + explanation + ", field=" + field
					+ ", validationType=" + validationType + "]";
		}
}
