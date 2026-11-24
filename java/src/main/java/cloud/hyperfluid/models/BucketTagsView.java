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
 * A bucket's tags. <code>wanted</code> is never substituted for <code>applied</code>: a tag the
 * spec asks for and the backend does not hold yet is shown as such.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketTagsView {
    @JsonProperty("applied")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<BucketTagInput>> applied = JsonField.missing();

    @JsonProperty("managed")
    private Boolean managed;

    @JsonProperty("wanted")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<BucketTagInput>> wanted = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketTagsView() {}

    private BucketTagsView(Builder builder) {
        this.applied = builder.applied.map(Utils::copyList);
        this.managed = builder.managed;
        this.wanted = builder.wanted.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketTagsView}.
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
        builder.applied = applied.map(Utils::mutableList);
        builder.managed = managed;
        builder.wanted = wanted.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The tags the backend holds, as the operator last read them back, the platform's ownership tag
     * left out. Absent: not read back yet, or the backend cannot say.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<BucketTagInput>> applied() {
        return applied.asOptional();
    }

    /**
     * Whether Hyperfluid manages the bucket's tags (the spec holds them).
     *
     * @return the value, never null
     */
    public Boolean managed() {
        return Utils.required(managed, "managed");
    }

    /**
     * The tags the bucket's spec asks for. Absent: Hyperfluid does not manage the bucket's tags
     * (any it holds were set outside Hyperfluid).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<BucketTagInput>> wanted() {
        return wanted.asOptional();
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
        BucketTagsView that = (BucketTagsView) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(managed, that.managed)
                && Objects.equals(wanted, that.wanted)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(applied, managed, wanted, additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketTagsView{"
                + "applied="
                + applied
                + ", managed="
                + managed
                + ", wanted="
                + wanted
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketTagsView}. */
    public static final class Builder {
        private JsonField<List<BucketTagInput>> applied = JsonField.missing();
        private Boolean managed;
        private JsonField<List<BucketTagInput>> wanted = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The tags the backend holds, as the operator last read them back, the platform's ownership
         * tag left out. Absent: not read back yet, or the backend cannot say.
         *
         * @param applied the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder applied(List<BucketTagInput> applied) {
            this.applied = JsonField.ofNullable(Utils.mutableList(applied));
            return this;
        }

        /**
         * Adds an item to {@code applied}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAppliedItem(BucketTagInput item) {
            List<BucketTagInput> items = this.applied.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.applied = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Whether Hyperfluid manages the bucket's tags (the spec holds them).
         *
         * @param managed the value
         * @return this builder
         */
        public Builder managed(Boolean managed) {
            this.managed = managed;
            return this;
        }

        /**
         * The tags the bucket's spec asks for. Absent: Hyperfluid does not manage the bucket's tags
         * (any it holds were set outside Hyperfluid).
         *
         * @param wanted the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder wanted(List<BucketTagInput> wanted) {
            this.wanted = JsonField.ofNullable(Utils.mutableList(wanted));
            return this;
        }

        /**
         * Adds an item to {@code wanted}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWantedItem(BucketTagInput item) {
            List<BucketTagInput> items = this.wanted.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.wanted = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code BucketTagsView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketTagsView build() {
            Utils.checkRequired(managed, "managed");
            return new BucketTagsView(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketTagsView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketTagsView fromJson(String json) {
        return Utils.parse(json, BucketTagsView.class);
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
