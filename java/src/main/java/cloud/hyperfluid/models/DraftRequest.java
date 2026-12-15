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
import java.util.UUID;

/**
 * What the browser sends to draft a Spec.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftRequest {
    @JsonProperty("answers")
    private List<DraftAnswer> answers;

    @JsonProperty("current")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DraftSpec> current = JsonField.missing();

    @JsonProperty("file")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FileSummary> file = JsonField.missing();

    @JsonProperty("focus")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DraftFocus> focus = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("parent_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> parentId = JsonField.missing();

    @JsonProperty("sentence")
    private String sentence;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftRequest() {}

    private DraftRequest(Builder builder) {
        this.answers = Utils.copyList(builder.answers);
        this.current = builder.current;
        this.file = builder.file;
        this.focus = builder.focus;
        this.name = builder.name;
        this.parentId = builder.parentId;
        this.sentence = builder.sentence;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftRequest}.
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
        builder.answers = Utils.mutableList(answers);
        builder.current = current;
        builder.file = file;
        builder.focus = focus;
        builder.name = name;
        builder.parentId = parentId;
        builder.sentence = sentence;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What the person answered to the questions of the first draft, and anything they added.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DraftAnswer>> answers() {
        return Optional.ofNullable(answers);
    }

    /**
     * The {@code current} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DraftSpec> current() {
        return current.asOptional();
    }

    /**
     * The {@code file} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FileSummary> file() {
        return file.asOptional();
    }

    /**
     * The {@code focus} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DraftFocus> focus() {
        return focus.asOptional();
    }

    /**
     * The product's name, when they gave one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The group the product goes in.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> parentId() {
        return parentId.asOptional();
    }

    /**
     * What the person wants, in their words (at most 4000 characters).
     *
     * @return the value, never null
     */
    public String sentence() {
        return Utils.required(sentence, "sentence");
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
        DraftRequest that = (DraftRequest) o;
        return Objects.equals(answers, that.answers)
                && Objects.equals(current, that.current)
                && Objects.equals(file, that.file)
                && Objects.equals(focus, that.focus)
                && Objects.equals(name, that.name)
                && Objects.equals(parentId, that.parentId)
                && Objects.equals(sentence, that.sentence)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                answers, current, file, focus, name, parentId, sentence, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftRequest{"
                + "answers="
                + answers
                + ", current="
                + current
                + ", file="
                + file
                + ", focus="
                + focus
                + ", name="
                + name
                + ", parentId="
                + parentId
                + ", sentence="
                + sentence
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftRequest}. */
    public static final class Builder {
        private List<DraftAnswer> answers;
        private JsonField<DraftSpec> current = JsonField.missing();
        private JsonField<FileSummary> file = JsonField.missing();
        private JsonField<DraftFocus> focus = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<UUID> parentId = JsonField.missing();
        private String sentence;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What the person answered to the questions of the first draft, and anything they added.
         *
         * @param answers the value
         * @return this builder
         */
        public Builder answers(List<DraftAnswer> answers) {
            this.answers = Utils.mutableList(answers);
            return this;
        }

        /**
         * Adds an item to {@code answers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAnswersItem(DraftAnswer item) {
            if (this.answers == null) {
                this.answers = new ArrayList<>();
            }
            this.answers.add(item);
            return this;
        }

        /**
         * The {@code current} property.
         *
         * @param current the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder current(DraftSpec current) {
            this.current = JsonField.ofNullable(current);
            return this;
        }

        /**
         * The {@code file} property.
         *
         * @param file the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder file(FileSummary file) {
            this.file = JsonField.ofNullable(file);
            return this;
        }

        /**
         * The {@code focus} property.
         *
         * @param focus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder focus(DraftFocus focus) {
            this.focus = JsonField.ofNullable(focus);
            return this;
        }

        /**
         * The product's name, when they gave one.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The group the product goes in.
         *
         * @param parentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder parentId(UUID parentId) {
            this.parentId = JsonField.ofNullable(parentId);
            return this;
        }

        /**
         * What the person wants, in their words (at most 4000 characters).
         *
         * @param sentence the value
         * @return this builder
         */
        public Builder sentence(String sentence) {
            this.sentence = sentence;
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
         * The {@code DraftRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftRequest build() {
            Utils.checkRequired(sentence, "sentence");
            return new DraftRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftRequest fromJson(String json) {
        return Utils.parse(json, DraftRequest.class);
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
