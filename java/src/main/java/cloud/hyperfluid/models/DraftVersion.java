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
import java.util.Optional;

/**
 * One version of the app the Assistant suggests: what it is for, what it does, the capabilities it
 * adds and what it needs on top of the versions before it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftVersion {
    @JsonProperty("capabilities")
    private List<String> capabilities;

    @JsonProperty("does")
    private List<String> does;

    @JsonProperty("n")
    private Integer n;

    @JsonProperty("needs")
    private List<VersionNeed> needs;

    @JsonProperty("summary")
    private String summary;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftVersion() {}

    private DraftVersion(Builder builder) {
        this.capabilities = Utils.copyList(builder.capabilities);
        this.does = Utils.copyList(builder.does);
        this.n = builder.n;
        this.needs = Utils.copyList(builder.needs);
        this.summary = builder.summary;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftVersion}.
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
        builder.capabilities = Utils.mutableList(capabilities);
        builder.does = Utils.mutableList(does);
        builder.n = n;
        builder.needs = Utils.mutableList(needs);
        builder.summary = summary;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The slugs of the capabilities it adds.
     *
     * @return the value, never null
     */
    public List<String> capabilities() {
        return Utils.required(capabilities, "capabilities");
    }

    /**
     * What a person can do with it: two or three short phrases.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> does() {
        return Optional.ofNullable(does);
    }

    /**
     * 1, 2 or 3.
     *
     * @return the value, never null
     */
    public Integer n() {
        return Utils.required(n, "n");
    }

    /**
     * What it needs that the versions before it do not have.
     *
     * @return the value, empty when unset
     */
    public Optional<List<VersionNeed>> needs() {
        return Optional.ofNullable(needs);
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> summary() {
        return Optional.ofNullable(summary);
    }

    /**
     * What it is for, in a few words.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        DraftVersion that = (DraftVersion) o;
        return Objects.equals(capabilities, that.capabilities)
                && Objects.equals(does, that.does)
                && Objects.equals(n, that.n)
                && Objects.equals(needs, that.needs)
                && Objects.equals(summary, that.summary)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capabilities, does, n, needs, summary, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftVersion{"
                + "capabilities="
                + capabilities
                + ", does="
                + does
                + ", n="
                + n
                + ", needs="
                + needs
                + ", summary="
                + summary
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftVersion}. */
    public static final class Builder {
        private List<String> capabilities;
        private List<String> does;
        private Integer n;
        private List<VersionNeed> needs;
        private String summary;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The slugs of the capabilities it adds.
         *
         * @param capabilities the value
         * @return this builder
         */
        public Builder capabilities(List<String> capabilities) {
            this.capabilities = Utils.mutableList(capabilities);
            return this;
        }

        /**
         * Adds an item to {@code capabilities}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCapabilitiesItem(String item) {
            if (this.capabilities == null) {
                this.capabilities = new ArrayList<>();
            }
            this.capabilities.add(item);
            return this;
        }

        /**
         * What a person can do with it: two or three short phrases.
         *
         * @param does the value
         * @return this builder
         */
        public Builder does(List<String> does) {
            this.does = Utils.mutableList(does);
            return this;
        }

        /**
         * Adds an item to {@code does}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDoesItem(String item) {
            if (this.does == null) {
                this.does = new ArrayList<>();
            }
            this.does.add(item);
            return this;
        }

        /**
         * 1, 2 or 3.
         *
         * @param n the value
         * @return this builder
         */
        public Builder n(Integer n) {
            this.n = n;
            return this;
        }

        /**
         * What it needs that the versions before it do not have.
         *
         * @param needs the value
         * @return this builder
         */
        public Builder needs(List<VersionNeed> needs) {
            this.needs = Utils.mutableList(needs);
            return this;
        }

        /**
         * Adds an item to {@code needs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeedsItem(VersionNeed item) {
            if (this.needs == null) {
                this.needs = new ArrayList<>();
            }
            this.needs.add(item);
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
            return this;
        }

        /**
         * What it is for, in a few words.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code DraftVersion}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftVersion build() {
            Utils.checkRequired(capabilities, "capabilities");
            Utils.checkRequired(n, "n");
            Utils.checkRequired(title, "title");
            return new DraftVersion(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftVersion}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftVersion fromJson(String json) {
        return Utils.parse(json, DraftVersion.class);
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
