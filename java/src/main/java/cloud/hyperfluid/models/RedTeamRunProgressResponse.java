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
 * Live progress, read from the CR's status while the run is active.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamRunProgressResponse {
    @JsonProperty("agents_spent")
    private Integer agentsSpent;

    @JsonProperty("skill_phase")
    private Integer skillPhase;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamRunProgressResponse() {}

    private RedTeamRunProgressResponse(Builder builder) {
        this.agentsSpent = builder.agentsSpent;
        this.skillPhase = builder.skillPhase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRunProgressResponse}.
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
        builder.agentsSpent = agentsSpent;
        builder.skillPhase = skillPhase;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code agents_spent} property.
     *
     * @return the value, never null
     */
    public Integer agentsSpent() {
        return Utils.required(agentsSpent, "agents_spent");
    }

    /**
     * 0 to 6, informational.
     *
     * @return the value, never null
     */
    public Integer skillPhase() {
        return Utils.required(skillPhase, "skill_phase");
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
        RedTeamRunProgressResponse that = (RedTeamRunProgressResponse) o;
        return Objects.equals(agentsSpent, that.agentsSpent)
                && Objects.equals(skillPhase, that.skillPhase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agentsSpent, skillPhase, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRunProgressResponse{"
                + "agentsSpent="
                + agentsSpent
                + ", skillPhase="
                + skillPhase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamRunProgressResponse}. */
    public static final class Builder {
        private Integer agentsSpent;
        private Integer skillPhase;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code agents_spent} property.
         *
         * @param agentsSpent the value
         * @return this builder
         */
        public Builder agentsSpent(Integer agentsSpent) {
            this.agentsSpent = agentsSpent;
            return this;
        }

        /**
         * 0 to 6, informational.
         *
         * @param skillPhase the value
         * @return this builder
         */
        public Builder skillPhase(Integer skillPhase) {
            this.skillPhase = skillPhase;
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
         * The {@code RedTeamRunProgressResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRunProgressResponse build() {
            Utils.checkRequired(agentsSpent, "agents_spent");
            Utils.checkRequired(skillPhase, "skill_phase");
            return new RedTeamRunProgressResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRunProgressResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRunProgressResponse fromJson(String json) {
        return Utils.parse(json, RedTeamRunProgressResponse.class);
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
