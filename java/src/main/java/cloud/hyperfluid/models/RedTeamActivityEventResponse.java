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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One tool call of an audit agent. Tokens only: an agent label of the runner's (<code>coordinator
 * </code>, <code>agent-&lt;n&gt;</code>), a tool, and what it worked on (a path in the audited
 * repository, or under <code>out/</code>, <code>prior/</code>, <code>skill/</code>; a search
 * pattern; the kind of agent a <code>task</code> delegated to). Never the model's prose. Render it
 * as text.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamActivityEventResponse {
    @JsonProperty("agent")
    private String agent;

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> target = JsonField.missing();

    @JsonProperty("tool")
    private String tool;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamActivityEventResponse() {}

    private RedTeamActivityEventResponse(Builder builder) {
        this.agent = builder.agent;
        this.at = builder.at;
        this.target = builder.target;
        this.tool = builder.tool;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamActivityEventResponse}.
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
        builder.agent = agent;
        builder.at = at;
        builder.target = target;
        builder.tool = tool;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code agent} property.
     *
     * @return the value, never null
     */
    public String agent() {
        return Utils.required(agent, "agent");
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code target} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> target() {
        return target.asOptional();
    }

    /**
     * <code>read</code>, <code>grep</code>, <code>glob</code>, <code>list</code>, <code>task</code>
     * , <code>write</code>, <code>edit</code>, <code>todowrite</code> or <code>hf_validate</code>.
     *
     * @return the value, never null
     */
    public String tool() {
        return Utils.required(tool, "tool");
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
        RedTeamActivityEventResponse that = (RedTeamActivityEventResponse) o;
        return Objects.equals(agent, that.agent)
                && Objects.equals(at, that.at)
                && Objects.equals(target, that.target)
                && Objects.equals(tool, that.tool)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(agent, at, target, tool, additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamActivityEventResponse{"
                + "agent="
                + agent
                + ", at="
                + at
                + ", target="
                + target
                + ", tool="
                + tool
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamActivityEventResponse}. */
    public static final class Builder {
        private String agent;
        private OffsetDateTime at;
        private JsonField<String> target = JsonField.missing();
        private String tool;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code agent} property.
         *
         * @param agent the value
         * @return this builder
         */
        public Builder agent(String agent) {
            this.agent = agent;
            return this;
        }

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(String target) {
            this.target = JsonField.ofNullable(target);
            return this;
        }

        /**
         * <code>read</code>, <code>grep</code>, <code>glob</code>, <code>list</code>, <code>task
         * </code>, <code>write</code>, <code>edit</code>, <code>todowrite</code> or <code>
         * hf_validate</code>.
         *
         * @param tool the value
         * @return this builder
         */
        public Builder tool(String tool) {
            this.tool = tool;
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
         * The {@code RedTeamActivityEventResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamActivityEventResponse build() {
            Utils.checkRequired(agent, "agent");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(tool, "tool");
            return new RedTeamActivityEventResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamActivityEventResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamActivityEventResponse fromJson(String json) {
        return Utils.parse(json, RedTeamActivityEventResponse.class);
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
