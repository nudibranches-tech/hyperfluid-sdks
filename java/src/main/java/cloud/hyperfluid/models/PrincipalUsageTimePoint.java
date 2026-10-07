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
 * One point of the consumption-over-time series, for a single principal.
 *
 * <p>Bucket geometry matches [<code>ModelUsageTimePoint</code>]. The principal fields carry the
 * same identity and name-resolution semantics as [<code>PrincipalUsage</code>]: <code>name</code>
 * is <code>None</code> for the unknown sentinel or a since-deleted principal, and <code>key_prefix
 * </code> is populated for API keys only.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PrincipalUsageTimePoint {
    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("key_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> keyPrefix = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("principal_id")
    private String principalId;

    @JsonProperty("principal_type")
    private String principalType;

    @JsonProperty("ts")
    private Long ts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrincipalUsageTimePoint() {}

    private PrincipalUsageTimePoint(Builder builder) {
        this.inputTokens = builder.inputTokens;
        this.keyPrefix = builder.keyPrefix;
        this.name = builder.name;
        this.outputTokens = builder.outputTokens;
        this.principalId = builder.principalId;
        this.principalType = builder.principalType;
        this.ts = builder.ts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrincipalUsageTimePoint}.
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
        builder.inputTokens = inputTokens;
        builder.keyPrefix = keyPrefix;
        builder.name = name;
        builder.outputTokens = outputTokens;
        builder.principalId = principalId;
        builder.principalType = principalType;
        builder.ts = ts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code input_tokens} property.
     *
     * @return the value, never null
     */
    public Long inputTokens() {
        return Utils.required(inputTokens, "input_tokens");
    }

    /**
     * The {@code key_prefix} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> keyPrefix() {
        return keyPrefix.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
    }

    /**
     * The {@code principal_id} property.
     *
     * @return the value, never null
     */
    public String principalId() {
        return Utils.required(principalId, "principal_id");
    }

    /**
     * The {@code principal_type} property.
     *
     * @return the value, never null
     */
    public String principalType() {
        return Utils.required(principalType, "principal_type");
    }

    /**
     * The {@code ts} property.
     *
     * @return the value, never null
     */
    public Long ts() {
        return Utils.required(ts, "ts");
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
        PrincipalUsageTimePoint that = (PrincipalUsageTimePoint) o;
        return Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(keyPrefix, that.keyPrefix)
                && Objects.equals(name, that.name)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(ts, that.ts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                inputTokens,
                keyPrefix,
                name,
                outputTokens,
                principalId,
                principalType,
                ts,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PrincipalUsageTimePoint{"
                + "inputTokens="
                + inputTokens
                + ", keyPrefix="
                + keyPrefix
                + ", name="
                + name
                + ", outputTokens="
                + outputTokens
                + ", principalId="
                + principalId
                + ", principalType="
                + principalType
                + ", ts="
                + ts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrincipalUsageTimePoint}. */
    public static final class Builder {
        private Long inputTokens;
        private JsonField<String> keyPrefix = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private Long outputTokens;
        private String principalId;
        private String principalType;
        private Long ts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code input_tokens} property.
         *
         * @param inputTokens the value
         * @return this builder
         */
        public Builder inputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }

        /**
         * The {@code key_prefix} property.
         *
         * @param keyPrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keyPrefix(String keyPrefix) {
            this.keyPrefix = JsonField.ofNullable(keyPrefix);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code output_tokens} property.
         *
         * @param outputTokens the value
         * @return this builder
         */
        public Builder outputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }

        /**
         * The {@code principal_id} property.
         *
         * @param principalId the value
         * @return this builder
         */
        public Builder principalId(String principalId) {
            this.principalId = principalId;
            return this;
        }

        /**
         * The {@code principal_type} property.
         *
         * @param principalType the value
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = principalType;
            return this;
        }

        /**
         * The {@code ts} property.
         *
         * @param ts the value
         * @return this builder
         */
        public Builder ts(Long ts) {
            this.ts = ts;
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
         * The {@code PrincipalUsageTimePoint}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrincipalUsageTimePoint build() {
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(principalId, "principal_id");
            Utils.checkRequired(principalType, "principal_type");
            Utils.checkRequired(ts, "ts");
            return new PrincipalUsageTimePoint(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrincipalUsageTimePoint}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrincipalUsageTimePoint fromJson(String json) {
        return Utils.parse(json, PrincipalUsageTimePoint.class);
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
