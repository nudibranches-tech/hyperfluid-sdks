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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The release sign-off (ADR-0060 D13.5, "Validation" on the canvas): an approval of layer <code>
 * release</code> on its <code>content_hash</code>, given while it runs on Staging. It may accept
 * known failures.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SignOffView {
    @JsonProperty("accepted_failing")
    private List<String> acceptedFailing;

    @JsonProperty("accepted_unchecked")
    private List<String> acceptedUnchecked;

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by")
    private UUID by;

    @JsonProperty("checked")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> checked = JsonField.missing();

    @JsonProperty("content_hash")
    private String contentHash;

    @JsonProperty("examples")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> examples = JsonField.missing();

    @JsonProperty("no_second_person")
    private Boolean noSecondPerson;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignOffView() {}

    private SignOffView(Builder builder) {
        this.acceptedFailing = Utils.copyList(builder.acceptedFailing);
        this.acceptedUnchecked = Utils.copyList(builder.acceptedUnchecked);
        this.at = builder.at;
        this.by = builder.by;
        this.checked = builder.checked;
        this.contentHash = builder.contentHash;
        this.examples = builder.examples;
        this.noSecondPerson = builder.noSecondPerson;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignOffView}.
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
        builder.acceptedFailing = Utils.mutableList(acceptedFailing);
        builder.acceptedUnchecked = Utils.mutableList(acceptedUnchecked);
        builder.at = at;
        builder.by = by;
        builder.checked = checked;
        builder.contentHash = contentHash;
        builder.examples = examples;
        builder.noSecondPerson = noSecondPerson;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The failing Examples the sign-off accepts ("1 failing: E-12, fix in C-215").
     *
     * @return the value, never null
     */
    public List<String> acceptedFailing() {
        return Utils.required(acceptedFailing, "accepted_failing");
    }

    /**
     * The Examples no Staging check ran, accepted explicitly by the person who signed off (decision
     * D9 of the UX revision).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> acceptedUnchecked() {
        return Optional.ofNullable(acceptedUnchecked);
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code by} property.
     *
     * @return the value, never null
     */
    public UUID by() {
        return Utils.required(by, "by");
    }

    /**
     * The {@code checked} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> checked() {
        return checked.asOptional();
    }

    /**
     * The {@code content_hash} property.
     *
     * @return the value, never null
     */
    public String contentHash() {
        return Utils.required(contentHash, "content_hash");
    }

    /**
     * The Examples of the release, and how many a Staging check ran, when the sign-off was given.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> examples() {
        return examples.asOptional();
    }

    /**
     * Given under Solo: no second person was asked for.
     *
     * @return the value, never null
     */
    public Boolean noSecondPerson() {
        return Utils.required(noSecondPerson, "no_second_person");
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
        SignOffView that = (SignOffView) o;
        return Objects.equals(acceptedFailing, that.acceptedFailing)
                && Objects.equals(acceptedUnchecked, that.acceptedUnchecked)
                && Objects.equals(at, that.at)
                && Objects.equals(by, that.by)
                && Objects.equals(checked, that.checked)
                && Objects.equals(contentHash, that.contentHash)
                && Objects.equals(examples, that.examples)
                && Objects.equals(noSecondPerson, that.noSecondPerson)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acceptedFailing,
                acceptedUnchecked,
                at,
                by,
                checked,
                contentHash,
                examples,
                noSecondPerson,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SignOffView{"
                + "acceptedFailing="
                + acceptedFailing
                + ", acceptedUnchecked="
                + acceptedUnchecked
                + ", at="
                + at
                + ", by="
                + by
                + ", checked="
                + checked
                + ", contentHash="
                + contentHash
                + ", examples="
                + examples
                + ", noSecondPerson="
                + noSecondPerson
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignOffView}. */
    public static final class Builder {
        private List<String> acceptedFailing;
        private List<String> acceptedUnchecked;
        private OffsetDateTime at;
        private UUID by;
        private JsonField<Integer> checked = JsonField.missing();
        private String contentHash;
        private JsonField<Integer> examples = JsonField.missing();
        private Boolean noSecondPerson;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The failing Examples the sign-off accepts ("1 failing: E-12, fix in C-215").
         *
         * @param acceptedFailing the value
         * @return this builder
         */
        public Builder acceptedFailing(List<String> acceptedFailing) {
            this.acceptedFailing = Utils.mutableList(acceptedFailing);
            return this;
        }

        /**
         * Adds an item to {@code accepted_failing}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAcceptedFailingItem(String item) {
            if (this.acceptedFailing == null) {
                this.acceptedFailing = new ArrayList<>();
            }
            this.acceptedFailing.add(item);
            return this;
        }

        /**
         * The Examples no Staging check ran, accepted explicitly by the person who signed off
         * (decision D9 of the UX revision).
         *
         * @param acceptedUnchecked the value
         * @return this builder
         */
        public Builder acceptedUnchecked(List<String> acceptedUnchecked) {
            this.acceptedUnchecked = Utils.mutableList(acceptedUnchecked);
            return this;
        }

        /**
         * Adds an item to {@code accepted_unchecked}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAcceptedUncheckedItem(String item) {
            if (this.acceptedUnchecked == null) {
                this.acceptedUnchecked = new ArrayList<>();
            }
            this.acceptedUnchecked.add(item);
            return this;
        }

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code by} property.
         *
         * @param by the value
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = by;
            return this;
        }

        /**
         * The {@code checked} property.
         *
         * @param checked the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder checked(Integer checked) {
            this.checked = JsonField.ofNullable(checked);
            return this;
        }

        /**
         * The {@code content_hash} property.
         *
         * @param contentHash the value
         * @return this builder
         */
        public Builder contentHash(String contentHash) {
            this.contentHash = contentHash;
            return this;
        }

        /**
         * The Examples of the release, and how many a Staging check ran, when the sign-off was
         * given.
         *
         * @param examples the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder examples(Integer examples) {
            this.examples = JsonField.ofNullable(examples);
            return this;
        }

        /**
         * Given under Solo: no second person was asked for.
         *
         * @param noSecondPerson the value
         * @return this builder
         */
        public Builder noSecondPerson(Boolean noSecondPerson) {
            this.noSecondPerson = noSecondPerson;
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
         * The {@code SignOffView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignOffView build() {
            Utils.checkRequired(acceptedFailing, "accepted_failing");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(by, "by");
            Utils.checkRequired(contentHash, "content_hash");
            Utils.checkRequired(noSecondPerson, "no_second_person");
            return new SignOffView(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignOffView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SignOffView fromJson(String json) {
        return Utils.parse(json, SignOffView.class);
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
