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
 * The Build of the commit a run pushed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructionBuild {
    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("failed")
    private Integer failed;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("items")
    private List<ItemTestState> items;

    @JsonProperty("passed")
    private Integer passed;

    @JsonProperty("skipped")
    private Integer skipped;

    @JsonProperty("status")
    private BuildStatus status;

    @JsonProperty("waiting")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BuildWaiting> waiting = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructionBuild() {}

    private InstructionBuild(Builder builder) {
        this.commitSha = builder.commitSha;
        this.failed = builder.failed;
        this.id = builder.id;
        this.items = Utils.copyList(builder.items);
        this.passed = builder.passed;
        this.skipped = builder.skipped;
        this.status = builder.status;
        this.waiting = builder.waiting;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructionBuild}.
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
        builder.commitSha = commitSha;
        builder.failed = failed;
        builder.id = id;
        builder.items = Utils.mutableList(items);
        builder.passed = passed;
        builder.skipped = skipped;
        builder.status = status;
        builder.waiting = waiting;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code commit_sha} property.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
    }

    /**
     * The {@code failed} property.
     *
     * @return the value, never null
     */
    public Integer failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The items the instruction wrote, each with what the tests say.
     *
     * @return the value, never null
     */
    public List<ItemTestState> items() {
        return Utils.required(items, "items");
    }

    /**
     * The {@code passed} property.
     *
     * @return the value, never null
     */
    public Integer passed() {
        return Utils.required(passed, "passed");
    }

    /**
     * The {@code skipped} property.
     *
     * @return the value, never null
     */
    public Integer skipped() {
        return Utils.required(skipped, "skipped");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public BuildStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code waiting} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BuildWaiting> waiting() {
        return waiting.asOptional();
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
        InstructionBuild that = (InstructionBuild) o;
        return Objects.equals(commitSha, that.commitSha)
                && Objects.equals(failed, that.failed)
                && Objects.equals(id, that.id)
                && Objects.equals(items, that.items)
                && Objects.equals(passed, that.passed)
                && Objects.equals(skipped, that.skipped)
                && Objects.equals(status, that.status)
                && Objects.equals(waiting, that.waiting)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                commitSha,
                failed,
                id,
                items,
                passed,
                skipped,
                status,
                waiting,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructionBuild{"
                + "commitSha="
                + commitSha
                + ", failed="
                + failed
                + ", id="
                + id
                + ", items="
                + items
                + ", passed="
                + passed
                + ", skipped="
                + skipped
                + ", status="
                + status
                + ", waiting="
                + waiting
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructionBuild}. */
    public static final class Builder {
        private String commitSha;
        private Integer failed;
        private UUID id;
        private List<ItemTestState> items;
        private Integer passed;
        private Integer skipped;
        private BuildStatus status;
        private JsonField<BuildWaiting> waiting = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code commit_sha} property.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
            return this;
        }

        /**
         * The {@code failed} property.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Integer failed) {
            this.failed = failed;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The items the instruction wrote, each with what the tests say.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<ItemTestState> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(ItemTestState item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
            return this;
        }

        /**
         * The {@code passed} property.
         *
         * @param passed the value
         * @return this builder
         */
        public Builder passed(Integer passed) {
            this.passed = passed;
            return this;
        }

        /**
         * The {@code skipped} property.
         *
         * @param skipped the value
         * @return this builder
         */
        public Builder skipped(Integer skipped) {
            this.skipped = skipped;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(BuildStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code waiting} property.
         *
         * @param waiting the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder waiting(BuildWaiting waiting) {
            this.waiting = JsonField.ofNullable(waiting);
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
         * The {@code InstructionBuild}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructionBuild build() {
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(items, "items");
            Utils.checkRequired(passed, "passed");
            Utils.checkRequired(skipped, "skipped");
            Utils.checkRequired(status, "status");
            return new InstructionBuild(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructionBuild}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructionBuild fromJson(String json) {
        return Utils.parse(json, InstructionBuild.class);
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
