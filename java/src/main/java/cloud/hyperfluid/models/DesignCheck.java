// This file is @generated
package cloud.hyperfluid.models;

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

/**
 * One check over the renders: "Contrast · 1 finding", or not run.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignCheck {
    @JsonProperty("check")
    private String check;

    @JsonProperty("findings")
    private Integer findings;

    @JsonProperty("ran")
    private Boolean ran;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignCheck() {}

    private DesignCheck(Builder builder) {
        this.check = builder.check;
        this.findings = builder.findings;
        this.ran = builder.ran;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignCheck}.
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
        builder.check = check;
        builder.findings = findings;
        builder.ran = ran;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>contrast</code>, <code>keyboard</code>, <code>tokens</code>, <code>translations</code>,
     * <code>vocabulary</code>.
     *
     * @return the value, never null
     */
    public String check() {
        return Utils.required(check, "check");
    }

    /**
     * The {@code findings} property.
     *
     * @return the value, never null
     */
    public Integer findings() {
        return Utils.required(findings, "findings");
    }

    /**
     * The capture ran it: false while nothing was captured (shown "—").
     *
     * @return the value, never null
     */
    public Boolean ran() {
        return Utils.required(ran, "ran");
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
        DesignCheck that = (DesignCheck) o;
        return Objects.equals(check, that.check)
                && Objects.equals(findings, that.findings)
                && Objects.equals(ran, that.ran)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(check, findings, ran, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignCheck{"
                + "check="
                + check
                + ", findings="
                + findings
                + ", ran="
                + ran
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignCheck}. */
    public static final class Builder {
        private String check;
        private Integer findings;
        private Boolean ran;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>contrast</code>, <code>keyboard</code>, <code>tokens</code>, <code>translations
         * </code>, <code>vocabulary</code>.
         *
         * @param check the value
         * @return this builder
         */
        public Builder check(String check) {
            this.check = check;
            return this;
        }

        /**
         * The {@code findings} property.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(Integer findings) {
            this.findings = findings;
            return this;
        }

        /**
         * The capture ran it: false while nothing was captured (shown "—").
         *
         * @param ran the value
         * @return this builder
         */
        public Builder ran(Boolean ran) {
            this.ran = ran;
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
         * The {@code DesignCheck}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignCheck build() {
            Utils.checkRequired(check, "check");
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(ran, "ran");
            return new DesignCheck(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignCheck}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignCheck fromJson(String json) {
        return Utils.parse(json, DesignCheck.class);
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
