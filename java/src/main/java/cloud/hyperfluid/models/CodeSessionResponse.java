// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Unions;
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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSessionResponse {
    @JsonProperty("failed_prompts")
    private Long failedPrompts;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("queued_prompts")
    private Long queuedPrompts;

    @JsonProperty("retry_pending")
    private Boolean retryPending;

    @JsonProperty("setup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CodeSetupDto> setup = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSessionResponse() {}

    private CodeSessionResponse(Builder builder) {
        this.failedPrompts = builder.failedPrompts;
        this.message = builder.message;
        this.model = builder.model;
        this.queuedPrompts = builder.queuedPrompts;
        this.retryPending = builder.retryPending;
        this.setup = builder.setup;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSessionResponse}.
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
        builder.failedPrompts = failedPrompts;
        builder.message = message;
        builder.model = model;
        builder.queuedPrompts = queuedPrompts;
        builder.retryPending = retryPending;
        builder.setup = setup;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link CodeSessionSummary}, which this schema extends.
     *
     * @return the properties of this part
     */
    public CodeSessionSummary codeSessionSummary() {
        return Unions.convert(additionalProperties, CodeSessionSummary.class);
    }

    /**
     * Prompts that will never be delivered (out of attempts, or refused by a rule), kept until the
     * queue's 72-hour sweep.
     *
     * @return the value, never null
     */
    public Long failedPrompts() {
        return Utils.required(failedPrompts, "failed_prompts");
    }

    /**
     * Status detail from the operator (why a session failed…).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * Default model of the session, <code>&lt;provider&gt;/&lt;model&gt;</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * Prompts waiting for the sandbox to be ready.
     *
     * @return the value, never null
     */
    public Long queuedPrompts() {
        return Utils.required(queuedPrompts, "queued_prompts");
    }

    /**
     * A retry was requested and the operator has not acted on it yet (for at most two minutes): the
     * phase still shows the failure.
     *
     * @return the value, never null
     */
    public Boolean retryPending() {
        return Utils.required(retryPending, "retry_pending");
    }

    /**
     * The {@code setup} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CodeSetupDto> setup() {
        return setup.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(codeSessionSummary().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        CodeSessionResponse that = (CodeSessionResponse) o;
        return Objects.equals(failedPrompts, that.failedPrompts)
                && Objects.equals(message, that.message)
                && Objects.equals(model, that.model)
                && Objects.equals(queuedPrompts, that.queuedPrompts)
                && Objects.equals(retryPending, that.retryPending)
                && Objects.equals(setup, that.setup)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                failedPrompts,
                message,
                model,
                queuedPrompts,
                retryPending,
                setup,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSessionResponse{"
                + "failedPrompts="
                + failedPrompts
                + ", message="
                + message
                + ", model="
                + model
                + ", queuedPrompts="
                + queuedPrompts
                + ", retryPending="
                + retryPending
                + ", setup="
                + setup
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSessionResponse}. */
    public static final class Builder {
        private Long failedPrompts;
        private JsonField<String> message = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private Long queuedPrompts;
        private Boolean retryPending;
        private JsonField<CodeSetupDto> setup = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link CodeSessionSummary}, which this schema extends.
         *
         * @param codeSessionSummary the properties
         * @return this builder
         */
        public Builder codeSessionSummary(CodeSessionSummary codeSessionSummary) {
            additionalProperties.putAll(Utils.properties(codeSessionSummary));
            return this;
        }

        /**
         * Prompts that will never be delivered (out of attempts, or refused by a rule), kept until
         * the queue's 72-hour sweep.
         *
         * @param failedPrompts the value
         * @return this builder
         */
        public Builder failedPrompts(Long failedPrompts) {
            this.failedPrompts = failedPrompts;
            return this;
        }

        /**
         * Status detail from the operator (why a session failed…).
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * Default model of the session, <code>&lt;provider&gt;/&lt;model&gt;</code>.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * Prompts waiting for the sandbox to be ready.
         *
         * @param queuedPrompts the value
         * @return this builder
         */
        public Builder queuedPrompts(Long queuedPrompts) {
            this.queuedPrompts = queuedPrompts;
            return this;
        }

        /**
         * A retry was requested and the operator has not acted on it yet (for at most two minutes):
         * the phase still shows the failure.
         *
         * @param retryPending the value
         * @return this builder
         */
        public Builder retryPending(Boolean retryPending) {
            this.retryPending = retryPending;
            return this;
        }

        /**
         * The {@code setup} property.
         *
         * @param setup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder setup(CodeSetupDto setup) {
            this.setup = JsonField.ofNullable(setup);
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
         * The {@code CodeSessionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSessionResponse build() {
            Utils.checkRequired(failedPrompts, "failed_prompts");
            Utils.checkRequired(queuedPrompts, "queued_prompts");
            Utils.checkRequired(retryPending, "retry_pending");
            return new CodeSessionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSessionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSessionResponse fromJson(String json) {
        return Utils.parse(json, CodeSessionResponse.class);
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
