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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationEventStepFinishedVariant {
    @JsonProperty("error_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ToolErrorCode> errorCode = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "step_finished";

    @JsonProperty("masked")
    private MaskedCount masked;

    @JsonProperty("ok")
    private Boolean ok;

    @JsonProperty("step")
    private Integer step;

    @JsonProperty("summary")
    private String summary;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationEventStepFinishedVariant() {}

    private LogInvestigationEventStepFinishedVariant(Builder builder) {
        this.errorCode = builder.errorCode;
        this.kind = builder.kind;
        this.masked = builder.masked;
        this.ok = builder.ok;
        this.step = builder.step;
        this.summary = builder.summary;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationEventStepFinishedVariant}.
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
        builder.errorCode = errorCode;
        builder.kind = kind;
        builder.masked = masked;
        builder.ok = ok;
        builder.step = step;
        builder.summary = summary;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code error_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ToolErrorCode> errorCode() {
        return errorCode.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code masked} property.
     *
     * @return the value, never null
     */
    public MaskedCount masked() {
        return Utils.required(masked, "masked");
    }

    /**
     * The {@code ok} property.
     *
     * @return the value, never null
     */
    public Boolean ok() {
        return Utils.required(ok, "ok");
    }

    /**
     * The {@code step} property.
     *
     * @return the value, never null
     */
    public Integer step() {
        return Utils.required(step, "step");
    }

    /**
     * Written by the tool, for example <code>1,284 matches on 4 of 6 pods</code>.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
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
        LogInvestigationEventStepFinishedVariant that =
                (LogInvestigationEventStepFinishedVariant) o;
        return Objects.equals(errorCode, that.errorCode)
                && Objects.equals(kind, that.kind)
                && Objects.equals(masked, that.masked)
                && Objects.equals(ok, that.ok)
                && Objects.equals(step, that.step)
                && Objects.equals(summary, that.summary)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(errorCode, kind, masked, ok, step, summary, additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationEventStepFinishedVariant{"
                + "errorCode="
                + errorCode
                + ", kind="
                + kind
                + ", masked="
                + masked
                + ", ok="
                + ok
                + ", step="
                + step
                + ", summary="
                + summary
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationEventStepFinishedVariant}. */
    public static final class Builder {
        private JsonField<ToolErrorCode> errorCode = JsonField.missing();
        private String kind = "step_finished";
        private MaskedCount masked;
        private Boolean ok;
        private Integer step;
        private String summary;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code error_code} property.
         *
         * @param errorCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorCode(ToolErrorCode errorCode) {
            this.errorCode = JsonField.ofNullable(errorCode);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code masked} property.
         *
         * @param masked the value
         * @return this builder
         */
        public Builder masked(MaskedCount masked) {
            this.masked = masked;
            return this;
        }

        /**
         * The {@code ok} property.
         *
         * @param ok the value
         * @return this builder
         */
        public Builder ok(Boolean ok) {
            this.ok = ok;
            return this;
        }

        /**
         * The {@code step} property.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(Integer step) {
            this.step = step;
            return this;
        }

        /**
         * Written by the tool, for example <code>1,284 matches on 4 of 6 pods</code>.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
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
         * The {@code LogInvestigationEventStepFinishedVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationEventStepFinishedVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(masked, "masked");
            Utils.checkRequired(ok, "ok");
            Utils.checkRequired(step, "step");
            Utils.checkRequired(summary, "summary");
            return new LogInvestigationEventStepFinishedVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationEventStepFinishedVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationEventStepFinishedVariant fromJson(String json) {
        return Utils.parse(json, LogInvestigationEventStepFinishedVariant.class);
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
