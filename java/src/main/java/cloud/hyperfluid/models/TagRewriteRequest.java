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
 * A rename, merge or delete of tags on every resource the caller may edit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TagRewriteRequest {
    @JsonProperty("action")
    private TagRewriteAction action;

    @JsonProperty("dry_run")
    private Boolean dryRun;

    @JsonProperty("from")
    private List<String> from;

    @JsonProperty("to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> to = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TagRewriteRequest() {}

    private TagRewriteRequest(Builder builder) {
        this.action = builder.action;
        this.dryRun = builder.dryRun;
        this.from = Utils.copyList(builder.from);
        this.to = builder.to;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TagRewriteRequest}.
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
        builder.action = action;
        builder.dryRun = dryRun;
        builder.from = Utils.mutableList(from);
        builder.to = to;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public TagRewriteAction action() {
        return Utils.required(action, "action");
    }

    /**
     * Count what would change without writing anything.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> dryRun() {
        return Optional.ofNullable(dryRun);
    }

    /**
     * The tags to replace: one for a rename or a delete, 2 to 20 for a merge. Any stored tag,
     * whatever the tag rule says of it.
     *
     * @return the value, never null
     */
    public List<String> from() {
        return Utils.required(from, "from");
    }

    /**
     * The tag put in their place: required for a rename (different from <code>from</code>) and a
     * merge (it may be one of <code>from</code>), absent for a delete. It must pass the tag rule,
     * reserved forms included.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> to() {
        return to.asOptional();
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
        TagRewriteRequest that = (TagRewriteRequest) o;
        return Objects.equals(action, that.action)
                && Objects.equals(dryRun, that.dryRun)
                && Objects.equals(from, that.from)
                && Objects.equals(to, that.to)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(action, dryRun, from, to, additionalProperties);
    }

    @Override
    public String toString() {
        return "TagRewriteRequest{"
                + "action="
                + action
                + ", dryRun="
                + dryRun
                + ", from="
                + from
                + ", to="
                + to
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TagRewriteRequest}. */
    public static final class Builder {
        private TagRewriteAction action;
        private Boolean dryRun;
        private List<String> from;
        private JsonField<String> to = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(TagRewriteAction action) {
            this.action = action;
            return this;
        }

        /**
         * Count what would change without writing anything.
         *
         * @param dryRun the value
         * @return this builder
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * The tags to replace: one for a rename or a delete, 2 to 20 for a merge. Any stored tag,
         * whatever the tag rule says of it.
         *
         * @param from the value
         * @return this builder
         */
        public Builder from(List<String> from) {
            this.from = Utils.mutableList(from);
            return this;
        }

        /**
         * Adds an item to {@code from}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFromItem(String item) {
            if (this.from == null) {
                this.from = new ArrayList<>();
            }
            this.from.add(item);
            return this;
        }

        /**
         * The tag put in their place: required for a rename (different from <code>from</code>) and
         * a merge (it may be one of <code>from</code>), absent for a delete. It must pass the tag
         * rule, reserved forms included.
         *
         * @param to the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder to(String to) {
            this.to = JsonField.ofNullable(to);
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
         * The {@code TagRewriteRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TagRewriteRequest build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(from, "from");
            return new TagRewriteRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code TagRewriteRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TagRewriteRequest fromJson(String json) {
        return Utils.parse(json, TagRewriteRequest.class);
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
