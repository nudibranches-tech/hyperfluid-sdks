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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One line of the release notes, with the Change it comes from.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Line {
    @JsonProperty("author")
    private UUID author;

    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("change_number")
    private Integer changeNumber;

    @JsonProperty("item_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> itemKey = JsonField.missing();

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Line() {}

    private Line(Builder builder) {
        this.author = builder.author;
        this.changeId = builder.changeId;
        this.changeNumber = builder.changeNumber;
        this.itemKey = builder.itemKey;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Line}.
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
        builder.author = author;
        builder.changeId = changeId;
        builder.changeNumber = changeNumber;
        builder.itemKey = itemKey;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code author} property.
     *
     * @return the value, never null
     */
    public UUID author() {
        return Utils.required(author, "author");
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, never null
     */
    public UUID changeId() {
        return Utils.required(changeId, "change_id");
    }

    /**
     * <code>C-&lt;n&gt;</code>.
     *
     * @return the value, never null
     */
    public Integer changeNumber() {
        return Utils.required(changeNumber, "change_number");
    }

    /**
     * The Spec item the line is about (<code>&lt;feature&gt;/&lt;kind&gt;/&lt;id&gt;</code>);
     * absent on a line that names no item (a Withdrawn Change, a note for users).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> itemKey() {
        return itemKey.asOptional();
    }

    /**
     * The {@code text} property.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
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
        Line that = (Line) o;
        return Objects.equals(author, that.author)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(changeNumber, that.changeNumber)
                && Objects.equals(itemKey, that.itemKey)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(author, changeId, changeNumber, itemKey, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "Line{"
                + "author="
                + author
                + ", changeId="
                + changeId
                + ", changeNumber="
                + changeNumber
                + ", itemKey="
                + itemKey
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Line}. */
    public static final class Builder {
        private UUID author;
        private UUID changeId;
        private Integer changeNumber;
        private JsonField<String> itemKey = JsonField.missing();
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code author} property.
         *
         * @param author the value
         * @return this builder
         */
        public Builder author(UUID author) {
            this.author = author;
            return this;
        }

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * <code>C-&lt;n&gt;</code>.
         *
         * @param changeNumber the value
         * @return this builder
         */
        public Builder changeNumber(Integer changeNumber) {
            this.changeNumber = changeNumber;
            return this;
        }

        /**
         * The Spec item the line is about (<code>&lt;feature&gt;/&lt;kind&gt;/&lt;id&gt;</code>);
         * absent on a line that names no item (a Withdrawn Change, a note for users).
         *
         * @param itemKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder itemKey(String itemKey) {
            this.itemKey = JsonField.ofNullable(itemKey);
            return this;
        }

        /**
         * The {@code text} property.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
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
         * The {@code Line}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Line build() {
            Utils.checkRequired(author, "author");
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(changeNumber, "change_number");
            Utils.checkRequired(text, "text");
            return new Line(this);
        }
    }

    /**
     * Parse {@code json} as {@code Line}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Line fromJson(String json) {
        return Utils.parse(json, Line.class);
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
