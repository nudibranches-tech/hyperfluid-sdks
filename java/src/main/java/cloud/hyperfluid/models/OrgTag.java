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
 * One tag of the organization, as the caller may read it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OrgTag {
    @JsonProperty("key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> key = JsonField.missing();

    @JsonProperty("kinds")
    private List<TaggedKindCount> kinds;

    @JsonProperty("tag")
    private String tag;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OrgTag() {}

    private OrgTag(Builder builder) {
        this.key = builder.key;
        this.kinds = Utils.copyList(builder.kinds);
        this.tag = builder.tag;
        this.total = builder.total;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OrgTag}.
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
        builder.key = key;
        builder.kinds = Utils.mutableList(kinds);
        builder.tag = tag;
        builder.total = total;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The part before the first <code>:</code>, when the tag reads as key:value.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> key() {
        return key.asOptional();
    }

    /**
     * The same count per kind, in kind order.
     *
     * @return the value, never null
     */
    public List<TaggedKindCount> kinds() {
        return Utils.required(kinds, "kinds");
    }

    /**
     * The {@code tag} property.
     *
     * @return the value, never null
     */
    public String tag() {
        return Utils.required(tag, "tag");
    }

    /**
     * Distinct resources the caller can read that carry it.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * The part after the first <code>:</code>, when the tag reads as key:value.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> value() {
        return value.asOptional();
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
        OrgTag that = (OrgTag) o;
        return Objects.equals(key, that.key)
                && Objects.equals(kinds, that.kinds)
                && Objects.equals(tag, that.tag)
                && Objects.equals(total, that.total)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, kinds, tag, total, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "OrgTag{"
                + "key="
                + key
                + ", kinds="
                + kinds
                + ", tag="
                + tag
                + ", total="
                + total
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OrgTag}. */
    public static final class Builder {
        private JsonField<String> key = JsonField.missing();
        private List<TaggedKindCount> kinds;
        private String tag;
        private Long total;
        private JsonField<String> value = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The part before the first <code>:</code>, when the tag reads as key:value.
         *
         * @param key the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder key(String key) {
            this.key = JsonField.ofNullable(key);
            return this;
        }

        /**
         * The same count per kind, in kind order.
         *
         * @param kinds the value
         * @return this builder
         */
        public Builder kinds(List<TaggedKindCount> kinds) {
            this.kinds = Utils.mutableList(kinds);
            return this;
        }

        /**
         * Adds an item to {@code kinds}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKindsItem(TaggedKindCount item) {
            if (this.kinds == null) {
                this.kinds = new ArrayList<>();
            }
            this.kinds.add(item);
            return this;
        }

        /**
         * The {@code tag} property.
         *
         * @param tag the value
         * @return this builder
         */
        public Builder tag(String tag) {
            this.tag = tag;
            return this;
        }

        /**
         * Distinct resources the caller can read that carry it.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * The part after the first <code>:</code>, when the tag reads as key:value.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(String value) {
            this.value = JsonField.ofNullable(value);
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
         * The {@code OrgTag}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OrgTag build() {
            Utils.checkRequired(kinds, "kinds");
            Utils.checkRequired(tag, "tag");
            Utils.checkRequired(total, "total");
            return new OrgTag(this);
        }
    }

    /**
     * Parse {@code json} as {@code OrgTag}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OrgTag fromJson(String json) {
        return Utils.parse(json, OrgTag.class);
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
