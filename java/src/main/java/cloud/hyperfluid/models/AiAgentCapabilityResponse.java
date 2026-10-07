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
 * One capability, as a client lists it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentCapabilityResponse {
    @JsonProperty("capability")
    private String capability;

    @JsonProperty("default_enabled")
    private Boolean defaultEnabled;

    @JsonProperty("description")
    private String description;

    @JsonProperty("name")
    private String name;

    @JsonProperty("needs_data_source")
    private Boolean needsDataSource;

    @JsonProperty("preamble")
    private String preamble;

    @JsonProperty("tools")
    private List<String> tools;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentCapabilityResponse() {}

    private AiAgentCapabilityResponse(Builder builder) {
        this.capability = builder.capability;
        this.defaultEnabled = builder.defaultEnabled;
        this.description = builder.description;
        this.name = builder.name;
        this.needsDataSource = builder.needsDataSource;
        this.preamble = builder.preamble;
        this.tools = Utils.copyList(builder.tools);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentCapabilityResponse}.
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
        builder.capability = capability;
        builder.defaultEnabled = defaultEnabled;
        builder.description = description;
        builder.name = name;
        builder.needsDataSource = needsDataSource;
        builder.preamble = preamble;
        builder.tools = Utils.mutableList(tools);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The word a user and the CLI use for it (<code>documents</code>, <code>platform-ops</code>),
     * and the value to send as <code>speciality</code> when creating it. Named for what a user is
     * choosing rather than for the CR field it lands in.
     *
     * @return the value, never null
     */
    public String capability() {
        return Utils.required(capability, "capability");
    }

    /**
     * Whether a client should offer it pre-selected: an agent with no capability registers no
     * dispatch tool and can answer nothing at all.
     *
     * @return the value, never null
     */
    public Boolean defaultEnabled() {
        return Utils.required(defaultEnabled, "default_enabled");
    }

    /**
     * One line for a client with no copy of its own. English: a client that translates its own copy
     * (the console) uses that instead.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * What the capability is called, and what a correspondent sees when it answers their mail
     * (#3479). Not translated, on purpose — a name that changed with the locale of whoever created
     * the agent would make that attribution unstable.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Whether this capability answers from a data source, so a client knows to ask for one. A
     * <code>documents</code> capability created without a dock says "I could not find anything",
     * which is indistinguishable from an empty corpus.
     *
     * @return the value, never null
     */
    public Boolean needsDataSource() {
        return Utils.required(needsDataSource, "needs_data_source");
    }

    /**
     * The instructions this capability runs with, before the user's own mission is layered on top.
     * Read-only, and returned for transparency rather than for a client to echo: <code>create
     * </code> composes it, and a caller that sends its own is taken at its word — which is how the
     * two would drift apart.
     *
     * @return the value, never null
     */
    public String preamble() {
        return Utils.required(preamble, "preamble");
    }

    /**
     * The commands and tools this capability is given. Informational — <code>create</code> fills it
     * in — but worth showing: it is the difference between what two capabilities can actually do.
     *
     * @return the value, never null
     */
    public List<String> tools() {
        return Utils.required(tools, "tools");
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
        AiAgentCapabilityResponse that = (AiAgentCapabilityResponse) o;
        return Objects.equals(capability, that.capability)
                && Objects.equals(defaultEnabled, that.defaultEnabled)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(needsDataSource, that.needsDataSource)
                && Objects.equals(preamble, that.preamble)
                && Objects.equals(tools, that.tools)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                capability,
                defaultEnabled,
                description,
                name,
                needsDataSource,
                preamble,
                tools,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentCapabilityResponse{"
                + "capability="
                + capability
                + ", defaultEnabled="
                + defaultEnabled
                + ", description="
                + description
                + ", name="
                + name
                + ", needsDataSource="
                + needsDataSource
                + ", preamble="
                + preamble
                + ", tools="
                + tools
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentCapabilityResponse}. */
    public static final class Builder {
        private String capability;
        private Boolean defaultEnabled;
        private String description;
        private String name;
        private Boolean needsDataSource;
        private String preamble;
        private List<String> tools;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The word a user and the CLI use for it (<code>documents</code>, <code>platform-ops</code>
         * ), and the value to send as <code>speciality</code> when creating it. Named for what a
         * user is choosing rather than for the CR field it lands in.
         *
         * @param capability the value
         * @return this builder
         */
        public Builder capability(String capability) {
            this.capability = capability;
            return this;
        }

        /**
         * Whether a client should offer it pre-selected: an agent with no capability registers no
         * dispatch tool and can answer nothing at all.
         *
         * @param defaultEnabled the value
         * @return this builder
         */
        public Builder defaultEnabled(Boolean defaultEnabled) {
            this.defaultEnabled = defaultEnabled;
            return this;
        }

        /**
         * One line for a client with no copy of its own. English: a client that translates its own
         * copy (the console) uses that instead.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * What the capability is called, and what a correspondent sees when it answers their mail
         * (#3479). Not translated, on purpose — a name that changed with the locale of whoever
         * created the agent would make that attribution unstable.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Whether this capability answers from a data source, so a client knows to ask for one. A
         * <code>documents</code> capability created without a dock says "I could not find
         * anything", which is indistinguishable from an empty corpus.
         *
         * @param needsDataSource the value
         * @return this builder
         */
        public Builder needsDataSource(Boolean needsDataSource) {
            this.needsDataSource = needsDataSource;
            return this;
        }

        /**
         * The instructions this capability runs with, before the user's own mission is layered on
         * top. Read-only, and returned for transparency rather than for a client to echo: <code>
         * create</code> composes it, and a caller that sends its own is taken at its word — which
         * is how the two would drift apart.
         *
         * @param preamble the value
         * @return this builder
         */
        public Builder preamble(String preamble) {
            this.preamble = preamble;
            return this;
        }

        /**
         * The commands and tools this capability is given. Informational — <code>create</code>
         * fills it in — but worth showing: it is the difference between what two capabilities can
         * actually do.
         *
         * @param tools the value
         * @return this builder
         */
        public Builder tools(List<String> tools) {
            this.tools = Utils.mutableList(tools);
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(String item) {
            if (this.tools == null) {
                this.tools = new ArrayList<>();
            }
            this.tools.add(item);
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
         * The {@code AiAgentCapabilityResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentCapabilityResponse build() {
            Utils.checkRequired(capability, "capability");
            Utils.checkRequired(defaultEnabled, "default_enabled");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(needsDataSource, "needs_data_source");
            Utils.checkRequired(preamble, "preamble");
            Utils.checkRequired(tools, "tools");
            return new AiAgentCapabilityResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentCapabilityResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentCapabilityResponse fromJson(String json) {
        return Utils.parse(json, AiAgentCapabilityResponse.class);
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
