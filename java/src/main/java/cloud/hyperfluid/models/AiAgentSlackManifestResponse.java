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
 * What a Slack workspace needs to host this agent's app.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentSlackManifestResponse {
    @JsonProperty("app_token_scope")
    private String appTokenScope;

    @JsonProperty("manifest")
    private String manifest;

    @JsonProperty("notes")
    private List<String> notes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentSlackManifestResponse() {}

    private AiAgentSlackManifestResponse(Builder builder) {
        this.appTokenScope = builder.appTokenScope;
        this.manifest = builder.manifest;
        this.notes = Utils.copyList(builder.notes);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentSlackManifestResponse}.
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
        builder.appTokenScope = appTokenScope;
        builder.manifest = manifest;
        builder.notes = Utils.mutableList(notes);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The scope of the app-level token to create by hand (a manifest cannot).
     *
     * @return the value, never null
     */
    public String appTokenScope() {
        return Utils.required(appTokenScope, "app_token_scope");
    }

    /**
     * The app manifest, YAML, named after the agent: paste it in "Create New App → From a
     * manifest".
     *
     * @return the value, never null
     */
    public String manifest() {
        return Utils.required(manifest, "manifest");
    }

    /**
     * What the workspace admin should know before installing it.
     *
     * @return the value, never null
     */
    public List<String> notes() {
        return Utils.required(notes, "notes");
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
        AiAgentSlackManifestResponse that = (AiAgentSlackManifestResponse) o;
        return Objects.equals(appTokenScope, that.appTokenScope)
                && Objects.equals(manifest, that.manifest)
                && Objects.equals(notes, that.notes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appTokenScope, manifest, notes, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentSlackManifestResponse{"
                + "appTokenScope="
                + appTokenScope
                + ", manifest="
                + manifest
                + ", notes="
                + notes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentSlackManifestResponse}. */
    public static final class Builder {
        private String appTokenScope;
        private String manifest;
        private List<String> notes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The scope of the app-level token to create by hand (a manifest cannot).
         *
         * @param appTokenScope the value
         * @return this builder
         */
        public Builder appTokenScope(String appTokenScope) {
            this.appTokenScope = appTokenScope;
            return this;
        }

        /**
         * The app manifest, YAML, named after the agent: paste it in "Create New App → From a
         * manifest".
         *
         * @param manifest the value
         * @return this builder
         */
        public Builder manifest(String manifest) {
            this.manifest = manifest;
            return this;
        }

        /**
         * What the workspace admin should know before installing it.
         *
         * @param notes the value
         * @return this builder
         */
        public Builder notes(List<String> notes) {
            this.notes = Utils.mutableList(notes);
            return this;
        }

        /**
         * Adds an item to {@code notes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNotesItem(String item) {
            if (this.notes == null) {
                this.notes = new ArrayList<>();
            }
            this.notes.add(item);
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
         * The {@code AiAgentSlackManifestResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentSlackManifestResponse build() {
            Utils.checkRequired(appTokenScope, "app_token_scope");
            Utils.checkRequired(manifest, "manifest");
            Utils.checkRequired(notes, "notes");
            return new AiAgentSlackManifestResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentSlackManifestResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentSlackManifestResponse fromJson(String json) {
        return Utils.parse(json, AiAgentSlackManifestResponse.class);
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
