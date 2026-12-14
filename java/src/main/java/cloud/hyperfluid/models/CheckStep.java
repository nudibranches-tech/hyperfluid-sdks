// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One step of a check as it ran: the request the console sent and what the app answered.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckStep {
    @JsonProperty("method")
    private String method;

    @JsonProperty("outcome")
    private Outcome outcome;

    @JsonProperty("path")
    private String path;

    @JsonProperty("request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> request = JsonField.missing();

    @JsonProperty("response")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> response = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> status = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckStep() {}

    private CheckStep(Builder builder) {
        this.method = builder.method;
        this.outcome = builder.outcome;
        this.path = builder.path;
        this.request = builder.request;
        this.response = builder.response;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckStep}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.method = method;
        builder.outcome = outcome;
        builder.path = path;
        builder.request = request;
        builder.response = response;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>GET</code>, <code>POST</code> or <code>PATCH</code>.
     *
     * @return the value, never null
     */
    public String method() {
        return Utils.required(method, "method");
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public Outcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The JSON body sent, cut short; absent on a <code>GET</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> request() {
        return request.asOptional();
    }

    /**
     * The body the app answered, cut short, or why there was no answer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> response() {
        return response.asOptional();
    }

    /**
     * The HTTP status the app answered; absent when it did not answer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> status() {
        return status.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CheckStep that = (CheckStep) o;
        return Objects.equals(method, that.method)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(path, that.path)
                && Objects.equals(request, that.request)
                && Objects.equals(response, that.response)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(method, outcome, path, request, response, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckStep{"
                + "method="
                + method
                + ", outcome="
                + outcome
                + ", path="
                + path
                + ", request="
                + request
                + ", response="
                + response
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckStep}. */
    public static final class Builder {
        private String method;
        private Outcome outcome;
        private String path;
        private JsonField<String> request = JsonField.missing();
        private JsonField<String> response = JsonField.missing();
        private JsonField<Integer> status = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>GET</code>, <code>POST</code> or <code>PATCH</code>.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(String method) {
            this.method = method;
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(Outcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The JSON body sent, cut short; absent on a <code>GET</code>.
         *
         * @param request the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder request(String request) {
            this.request = JsonField.ofNullable(request);
            return this;
        }

        /**
         * The body the app answered, cut short, or why there was no answer.
         *
         * @param response the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder response(String response) {
            this.response = JsonField.ofNullable(response);
            return this;
        }

        /**
         * The HTTP status the app answered; absent when it did not answer.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(Integer status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code CheckStep}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckStep build() {
            Utils.checkRequired(method, "method");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(path, "path");
            return new CheckStep(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckStep}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CheckStep fromJson(String json) {
        return Utils.parse(json, CheckStep.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
