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
 * One step of a written check, as the console will send it: a record an earlier step made is named
 * in the path between braces.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlannedStep {
    @JsonProperty("expect_fields")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expectFields = JsonField.missing();

    @JsonProperty("expect_rule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> expectRule = JsonField.missing();

    @JsonProperty("expect_status")
    private Integer expectStatus;

    @JsonProperty("method")
    private String method;

    @JsonProperty("path")
    private String path;

    @JsonProperty("request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> request = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlannedStep() {}

    private PlannedStep(Builder builder) {
        this.expectFields = builder.expectFields;
        this.expectRule = builder.expectRule;
        this.expectStatus = builder.expectStatus;
        this.method = builder.method;
        this.path = builder.path;
        this.request = builder.request;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlannedStep}.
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
        builder.expectFields = expectFields;
        builder.expectRule = expectRule;
        builder.expectStatus = expectStatus;
        builder.method = method;
        builder.path = path;
        builder.request = request;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The fields the answer must hold, as JSON.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expectFields() {
        return expectFields.asOptional();
    }

    /**
     * The Rule that must refuse the call.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> expectRule() {
        return expectRule.asOptional();
    }

    /**
     * The {@code expect_status} property.
     *
     * @return the value, never null
     */
    public Integer expectStatus() {
        return Utils.required(expectStatus, "expect_status");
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
     * The {@code path} property.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The JSON body sent; absent on a <code>GET</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> request() {
        return request.asOptional();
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
        PlannedStep that = (PlannedStep) o;
        return Objects.equals(expectFields, that.expectFields)
                && Objects.equals(expectRule, that.expectRule)
                && Objects.equals(expectStatus, that.expectStatus)
                && Objects.equals(method, that.method)
                && Objects.equals(path, that.path)
                && Objects.equals(request, that.request)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                expectFields,
                expectRule,
                expectStatus,
                method,
                path,
                request,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlannedStep{"
                + "expectFields="
                + expectFields
                + ", expectRule="
                + expectRule
                + ", expectStatus="
                + expectStatus
                + ", method="
                + method
                + ", path="
                + path
                + ", request="
                + request
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlannedStep}. */
    public static final class Builder {
        private JsonField<String> expectFields = JsonField.missing();
        private JsonField<String> expectRule = JsonField.missing();
        private Integer expectStatus;
        private String method;
        private String path;
        private JsonField<String> request = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The fields the answer must hold, as JSON.
         *
         * @param expectFields the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expectFields(String expectFields) {
            this.expectFields = JsonField.ofNullable(expectFields);
            return this;
        }

        /**
         * The Rule that must refuse the call.
         *
         * @param expectRule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expectRule(String expectRule) {
            this.expectRule = JsonField.ofNullable(expectRule);
            return this;
        }

        /**
         * The {@code expect_status} property.
         *
         * @param expectStatus the value
         * @return this builder
         */
        public Builder expectStatus(Integer expectStatus) {
            this.expectStatus = expectStatus;
            return this;
        }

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
         * The JSON body sent; absent on a <code>GET</code>.
         *
         * @param request the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder request(String request) {
            this.request = JsonField.ofNullable(request);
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
         * The {@code PlannedStep}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlannedStep build() {
            Utils.checkRequired(expectStatus, "expect_status");
            Utils.checkRequired(method, "method");
            Utils.checkRequired(path, "path");
            return new PlannedStep(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlannedStep}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlannedStep fromJson(String json) {
        return Utils.parse(json, PlannedStep.class);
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
