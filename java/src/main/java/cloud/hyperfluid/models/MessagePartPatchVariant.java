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
 * A filesystem patch the agent applied; lists the changed files.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MessagePartPatchVariant {
    @JsonProperty("files")
    private List<String> files;

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("kind")
    private String kind = "patch";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MessagePartPatchVariant() {}

    private MessagePartPatchVariant(Builder builder) {
        this.files = Utils.copyList(builder.files);
        this.id = builder.id;
        this.kind = builder.kind;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MessagePartPatchVariant}.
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
        builder.files = Utils.mutableList(files);
        builder.id = id;
        builder.kind = kind;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code files} property.
     *
     * @return the value, never null
     */
    public List<String> files() {
        return Utils.required(files, "files");
    }

    /**
     * opencode part id (<code>prt_...</code>); see <code>Text::id</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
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
        MessagePartPatchVariant that = (MessagePartPatchVariant) o;
        return Objects.equals(files, that.files)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(files, id, kind, additionalProperties);
    }

    @Override
    public String toString() {
        return "MessagePartPatchVariant{"
                + "files="
                + files
                + ", id="
                + id
                + ", kind="
                + kind
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MessagePartPatchVariant}. */
    public static final class Builder {
        private List<String> files;
        private JsonField<String> id = JsonField.missing();
        private String kind = "patch";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code files} property.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(List<String> files) {
            this.files = Utils.mutableList(files);
            return this;
        }

        /**
         * Adds an item to {@code files}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFilesItem(String item) {
            if (this.files == null) {
                this.files = new ArrayList<>();
            }
            this.files.add(item);
            return this;
        }

        /**
         * opencode part id (<code>prt_...</code>); see <code>Text::id</code>.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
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
         * The {@code MessagePartPatchVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MessagePartPatchVariant build() {
            Utils.checkRequired(files, "files");
            Utils.checkRequired(kind, "kind");
            return new MessagePartPatchVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code MessagePartPatchVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MessagePartPatchVariant fromJson(String json) {
        return Utils.parse(json, MessagePartPatchVariant.class);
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
