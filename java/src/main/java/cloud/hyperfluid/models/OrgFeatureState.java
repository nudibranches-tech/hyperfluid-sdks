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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgFeatureState {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("feature")
    private OrgFeature feature;

    @JsonProperty("requestable")
    private Boolean requestable;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgFeatureState() {}

    private OrgFeatureState(Builder builder) {
        this.available = builder.available;
        this.enabled = builder.enabled;
        this.feature = builder.feature;
        this.requestable = builder.requestable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgFeatureState}.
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
        builder.available = available;
        builder.enabled = enabled;
        builder.feature = feature;
        builder.requestable = requestable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether this deployment ships the product at all: its own Helm switch and every switch of
     * what it requires, transitively, are on. A product that is not <code>available</code> cannot
     * be requested (<code>FEATURE_UNAVAILABLE</code>); one that is <code>available</code> but not
     * <code>enabled</code> can (ADR-0077).
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public OrgFeature feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * Whether the organization may ask for the product through an access request (ADR-0077): false
     * for a product only a platform admin turns on from the cockpit, or one that needs such a
     * product the org lacks. The console shows no request form and no locked entry for it.
     *
     * @return the value, never null
     */
    public Boolean requestable() {
        return Utils.required(requestable, "requestable");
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
        OrgFeatureState that = (OrgFeatureState) o;
        return Objects.equals(available, that.available)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(feature, that.feature)
                && Objects.equals(requestable, that.requestable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(available, enabled, feature, requestable, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgFeatureState{"
                + "available="
                + available
                + ", enabled="
                + enabled
                + ", feature="
                + feature
                + ", requestable="
                + requestable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgFeatureState}. */
    public static final class Builder {
        private Boolean available;
        private Boolean enabled;
        private OrgFeature feature;
        private Boolean requestable;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether this deployment ships the product at all: its own Helm switch and every switch of
         * what it requires, transitively, are on. A product that is not <code>available</code>
         * cannot be requested (<code>FEATURE_UNAVAILABLE</code>); one that is <code>available
         * </code> but not <code>enabled</code> can (ADR-0077).
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(OrgFeature feature) {
            this.feature = feature;
            return this;
        }

        /**
         * Whether the organization may ask for the product through an access request (ADR-0077):
         * false for a product only a platform admin turns on from the cockpit, or one that needs
         * such a product the org lacks. The console shows no request form and no locked entry for
         * it.
         *
         * @param requestable the value
         * @return this builder
         */
        public Builder requestable(Boolean requestable) {
            this.requestable = requestable;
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
         * The {@code OrgFeatureState}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgFeatureState build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(requestable, "requestable");
            return new OrgFeatureState(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgFeatureState}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgFeatureState fromJson(String json) {
        return Utils.parse(json, OrgFeatureState.class);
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
