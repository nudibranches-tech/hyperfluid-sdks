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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The names the revision of an application may be changed to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdRevisionOptionsResponse {
    @JsonProperty("branches")
    private List<String> branches;

    @JsonProperty("current")
    private String current;

    @JsonProperty("kind")
    private ArgocdSourceKind kind;

    @JsonProperty("listable")
    private Boolean listable;

    @JsonProperty("original")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> original = JsonField.missing();

    @JsonProperty("tags")
    private List<String> tags;

    @JsonProperty("versions")
    private List<String> versions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdRevisionOptionsResponse() {}

    private ArgocdRevisionOptionsResponse(Builder builder) {
        this.branches = Utils.copyList(builder.branches);
        this.current = builder.current;
        this.kind = builder.kind;
        this.listable = builder.listable;
        this.original = builder.original;
        this.tags = Utils.copyList(builder.tags);
        this.versions = Utils.copyList(builder.versions);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdRevisionOptionsResponse}.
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
        builder.branches = Utils.mutableList(branches);
        builder.current = current;
        builder.kind = kind;
        builder.listable = listable;
        builder.original = original;
        builder.tags = Utils.mutableList(tags);
        builder.versions = Utils.mutableList(versions);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code branches} property.
     *
     * @return the value, never null
     */
    public List<String> branches() {
        return Utils.required(branches, "branches");
    }

    /**
     * What the application tracks now.
     *
     * @return the value, never null
     */
    public String current() {
        return Utils.required(current, "current");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ArgocdSourceKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * <code>false</code> when Argo CD refused to list: the client offers free text.
     *
     * @return the value, never null
     */
    public Boolean listable() {
        return Utils.required(listable, "listable");
    }

    /**
     * What it tracked before Hyperfluid changed it, while a change is open.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> original() {
        return original.asOptional();
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, never null
     */
    public List<String> tags() {
        return Utils.required(tags, "tags");
    }

    /**
     * Chart versions or OCI tags.
     *
     * @return the value, never null
     */
    public List<String> versions() {
        return Utils.required(versions, "versions");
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
        ArgocdRevisionOptionsResponse that = (ArgocdRevisionOptionsResponse) o;
        return Objects.equals(branches, that.branches)
                && Objects.equals(current, that.current)
                && Objects.equals(kind, that.kind)
                && Objects.equals(listable, that.listable)
                && Objects.equals(original, that.original)
                && Objects.equals(tags, that.tags)
                && Objects.equals(versions, that.versions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                branches, current, kind, listable, original, tags, versions, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdRevisionOptionsResponse{"
                + "branches="
                + branches
                + ", current="
                + current
                + ", kind="
                + kind
                + ", listable="
                + listable
                + ", original="
                + original
                + ", tags="
                + tags
                + ", versions="
                + versions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdRevisionOptionsResponse}. */
    public static final class Builder {
        private List<String> branches;
        private String current;
        private ArgocdSourceKind kind;
        private Boolean listable;
        private JsonField<String> original = JsonField.missing();
        private List<String> tags;
        private List<String> versions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code branches} property.
         *
         * @param branches the value
         * @return this builder
         */
        public Builder branches(List<String> branches) {
            this.branches = Utils.mutableList(branches);
            return this;
        }

        /**
         * Adds an item to {@code branches}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBranchesItem(String item) {
            if (this.branches == null) {
                this.branches = new ArrayList<>();
            }
            this.branches.add(item);
            return this;
        }

        /**
         * What the application tracks now.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(String current) {
            this.current = current;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ArgocdSourceKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * <code>false</code> when Argo CD refused to list: the client offers free text.
         *
         * @param listable the value
         * @return this builder
         */
        public Builder listable(Boolean listable) {
            this.listable = listable;
            return this;
        }

        /**
         * What it tracked before Hyperfluid changed it, while a change is open.
         *
         * @param original the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder original(String original) {
            this.original = JsonField.ofNullable(original);
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
            return this;
        }

        /**
         * Chart versions or OCI tags.
         *
         * @param versions the value
         * @return this builder
         */
        public Builder versions(List<String> versions) {
            this.versions = Utils.mutableList(versions);
            return this;
        }

        /**
         * Adds an item to {@code versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVersionsItem(String item) {
            if (this.versions == null) {
                this.versions = new ArrayList<>();
            }
            this.versions.add(item);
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
         * The {@code ArgocdRevisionOptionsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdRevisionOptionsResponse build() {
            Utils.checkRequired(branches, "branches");
            Utils.checkRequired(current, "current");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(listable, "listable");
            Utils.checkRequired(tags, "tags");
            Utils.checkRequired(versions, "versions");
            return new ArgocdRevisionOptionsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdRevisionOptionsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdRevisionOptionsResponse fromJson(String json) {
        return Utils.parse(json, ArgocdRevisionOptionsResponse.class);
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
