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
 * The chips above the table.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PortfolioCounts {
    @JsonProperty("changing")
    private Integer changing;

    @JsonProperty("in_use")
    private Integer inUse;

    @JsonProperty("waiting_approval")
    private Integer waitingApproval;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PortfolioCounts() {}

    private PortfolioCounts(Builder builder) {
        this.changing = builder.changing;
        this.inUse = builder.inUse;
        this.waitingApproval = builder.waitingApproval;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PortfolioCounts}.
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
        builder.changing = changing;
        builder.inUse = inUse;
        builder.waitingApproval = waitingApproval;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Apps with work in progress.
     *
     * @return the value, never null
     */
    public Integer changing() {
        return Utils.required(changing, "changing");
    }

    /**
     * Apps with a version in use.
     *
     * @return the value, never null
     */
    public Integer inUse() {
        return Utils.required(inUse, "in_use");
    }

    /**
     * Apps with a version waiting for the approvals the rules ask.
     *
     * @return the value, never null
     */
    public Integer waitingApproval() {
        return Utils.required(waitingApproval, "waiting_approval");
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
        PortfolioCounts that = (PortfolioCounts) o;
        return Objects.equals(changing, that.changing)
                && Objects.equals(inUse, that.inUse)
                && Objects.equals(waitingApproval, that.waitingApproval)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changing, inUse, waitingApproval, additionalProperties);
    }

    @Override
    public String toString() {
        return "PortfolioCounts{"
                + "changing="
                + changing
                + ", inUse="
                + inUse
                + ", waitingApproval="
                + waitingApproval
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PortfolioCounts}. */
    public static final class Builder {
        private Integer changing;
        private Integer inUse;
        private Integer waitingApproval;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Apps with work in progress.
         *
         * @param changing the value
         * @return this builder
         */
        public Builder changing(Integer changing) {
            this.changing = changing;
            return this;
        }

        /**
         * Apps with a version in use.
         *
         * @param inUse the value
         * @return this builder
         */
        public Builder inUse(Integer inUse) {
            this.inUse = inUse;
            return this;
        }

        /**
         * Apps with a version waiting for the approvals the rules ask.
         *
         * @param waitingApproval the value
         * @return this builder
         */
        public Builder waitingApproval(Integer waitingApproval) {
            this.waitingApproval = waitingApproval;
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
         * The {@code PortfolioCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PortfolioCounts build() {
            Utils.checkRequired(changing, "changing");
            Utils.checkRequired(inUse, "in_use");
            Utils.checkRequired(waitingApproval, "waiting_approval");
            return new PortfolioCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code PortfolioCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PortfolioCounts fromJson(String json) {
        return Utils.parse(json, PortfolioCounts.class);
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
