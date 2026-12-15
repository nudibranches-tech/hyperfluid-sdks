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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateChangeRequest {
    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChangeKind> kind = JsonField.missing();

    @JsonProperty("sentence")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sentence = JsonField.missing();

    @JsonProperty("slug")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> slug = JsonField.missing();

    @JsonProperty("start_from")
    private StartFrom startFrom;

    @JsonProperty("title")
    private String title;

    @JsonProperty("why")
    private String why;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateChangeRequest() {}

    private CreateChangeRequest(Builder builder) {
        this.kind = builder.kind;
        this.sentence = builder.sentence;
        this.slug = builder.slug;
        this.startFrom = builder.startFrom;
        this.title = builder.title;
        this.why = builder.why;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateChangeRequest}.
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
        builder.kind = kind;
        builder.sentence = sentence;
        builder.slug = slug;
        builder.startFrom = startFrom;
        builder.title = title;
        builder.why = why;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChangeKind> kind() {
        return kind.asOptional();
    }

    /**
     * What the expert wants, in their words; required by <code>assist</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sentence() {
        return sentence.asOptional();
    }

    /**
     * The folder of the Change under <code>openspec/changes/</code>; made from the title when
     * absent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> slug() {
        return slug.asOptional();
    }

    /**
     * The {@code start_from} property.
     *
     * @return the value, never null
     */
    public StartFrom startFrom() {
        return Utils.required(startFrom, "start_from");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code why} property.
     *
     * @return the value, never null
     */
    public String why() {
        return Utils.required(why, "why");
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
        CreateChangeRequest that = (CreateChangeRequest) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(sentence, that.sentence)
                && Objects.equals(slug, that.slug)
                && Objects.equals(startFrom, that.startFrom)
                && Objects.equals(title, that.title)
                && Objects.equals(why, that.why)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, sentence, slug, startFrom, title, why, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateChangeRequest{"
                + "kind="
                + kind
                + ", sentence="
                + sentence
                + ", slug="
                + slug
                + ", startFrom="
                + startFrom
                + ", title="
                + title
                + ", why="
                + why
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateChangeRequest}. */
    public static final class Builder {
        private JsonField<ChangeKind> kind = JsonField.missing();
        private JsonField<String> sentence = JsonField.missing();
        private JsonField<String> slug = JsonField.missing();
        private StartFrom startFrom;
        private String title;
        private String why;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(ChangeKind kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * What the expert wants, in their words; required by <code>assist</code>.
         *
         * @param sentence the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sentence(String sentence) {
            this.sentence = JsonField.ofNullable(sentence);
            return this;
        }

        /**
         * The folder of the Change under <code>openspec/changes/</code>; made from the title when
         * absent.
         *
         * @param slug the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = JsonField.ofNullable(slug);
            return this;
        }

        /**
         * The {@code start_from} property.
         *
         * @param startFrom the value
         * @return this builder
         */
        public Builder startFrom(StartFrom startFrom) {
            this.startFrom = startFrom;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code why} property.
         *
         * @param why the value
         * @return this builder
         */
        public Builder why(String why) {
            this.why = why;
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
         * The {@code CreateChangeRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateChangeRequest build() {
            Utils.checkRequired(startFrom, "start_from");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(why, "why");
            return new CreateChangeRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateChangeRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateChangeRequest fromJson(String json) {
        return Utils.parse(json, CreateChangeRequest.class);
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
