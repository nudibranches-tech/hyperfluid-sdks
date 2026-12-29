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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * An organization's stored rule.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChannelRuleView {
    @JsonProperty("limits")
    private ChannelLimits limits;

    @JsonProperty("rights")
    private List<ChannelRight> rights;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChannelRuleView() {}

    private ChannelRuleView(Builder builder) {
        this.limits = builder.limits;
        this.rights = Utils.copyList(builder.rights);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChannelRuleView}.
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
        builder.limits = limits;
        builder.rights = Utils.mutableList(rights);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code limits} property.
     *
     * @return the value, never null
     */
    public ChannelLimits limits() {
        return Utils.required(limits, "limits");
    }

    /**
     * The {@code rights} property.
     *
     * @return the value, never null
     */
    public List<ChannelRight> rights() {
        return Utils.required(rights, "rights");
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
        ChannelRuleView that = (ChannelRuleView) o;
        return Objects.equals(limits, that.limits)
                && Objects.equals(rights, that.rights)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(limits, rights, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChannelRuleView{"
                + "limits="
                + limits
                + ", rights="
                + rights
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChannelRuleView}. */
    public static final class Builder {
        private ChannelLimits limits;
        private List<ChannelRight> rights;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code limits} property.
         *
         * @param limits the value
         * @return this builder
         */
        public Builder limits(ChannelLimits limits) {
            this.limits = limits;
            return this;
        }

        /**
         * The {@code rights} property.
         *
         * @param rights the value
         * @return this builder
         */
        public Builder rights(List<ChannelRight> rights) {
            this.rights = Utils.mutableList(rights);
            return this;
        }

        /**
         * Adds an item to {@code rights}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRightsItem(ChannelRight item) {
            if (this.rights == null) {
                this.rights = new ArrayList<>();
            }
            this.rights.add(item);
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
         * The {@code ChannelRuleView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChannelRuleView build() {
            Utils.checkRequired(limits, "limits");
            Utils.checkRequired(rights, "rights");
            return new ChannelRuleView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChannelRuleView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChannelRuleView fromJson(String json) {
        return Utils.parse(json, ChannelRuleView.class);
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
