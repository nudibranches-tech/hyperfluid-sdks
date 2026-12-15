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
 * One thing that waits on a person.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InboxItem {
    @JsonProperty("approval")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InboxApproval> approval = JsonField.missing();

    @JsonProperty("change")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InboxChange> change = JsonField.missing();

    @JsonProperty("failing_examples")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> failingExamples = JsonField.missing();

    @JsonProperty("from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> from = JsonField.missing();

    @JsonProperty("kind")
    private InboxKind kind;

    @JsonProperty("mine")
    private Boolean mine;

    @JsonProperty("product_id")
    private UUID productId;

    @JsonProperty("product_name")
    private String productName;

    @JsonProperty("release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseRef> release = JsonField.missing();

    @JsonProperty("since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> since = JsonField.missing();

    @JsonProperty("step")
    private NextStep step;

    @JsonProperty("who")
    private List<Assignee> who;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InboxItem() {}

    private InboxItem(Builder builder) {
        this.approval = builder.approval;
        this.change = builder.change;
        this.failingExamples = builder.failingExamples;
        this.from = builder.from;
        this.kind = builder.kind;
        this.mine = builder.mine;
        this.productId = builder.productId;
        this.productName = builder.productName;
        this.release = builder.release;
        this.since = builder.since;
        this.step = builder.step;
        this.who = Utils.copyList(builder.who);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InboxItem}.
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
        builder.approval = approval;
        builder.change = change;
        builder.failingExamples = failingExamples;
        builder.from = from;
        builder.kind = kind;
        builder.mine = mine;
        builder.productId = productId;
        builder.productName = productName;
        builder.release = release;
        builder.since = since;
        builder.step = step;
        builder.who = Utils.mutableList(who);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code approval} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InboxApproval> approval() {
        return approval.asOptional();
    }

    /**
     * The {@code change} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InboxChange> change() {
        return change.asOptional();
    }

    /**
     * The Examples failing, on a <code>failing</code> row about the product's Spec.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> failingExamples() {
        return failingExamples.asOptional();
    }

    /**
     * The person whose step asked for it (who submitted, who put it on Staging…); absent when
     * nothing records one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> from() {
        return from.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public InboxKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The caller is among them.
     *
     * @return the value, never null
     */
    public Boolean mine() {
        return Utils.required(mine, "mine");
    }

    /**
     * The {@code product_id} property.
     *
     * @return the value, never null
     */
    public UUID productId() {
        return Utils.required(productId, "product_id");
    }

    /**
     * The {@code product_name} property.
     *
     * @return the value, never null
     */
    public String productName() {
        return Utils.required(productName, "product_name");
    }

    /**
     * The {@code release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseRef> release() {
        return release.asOptional();
    }

    /**
     * Since when it waits; absent when nothing records it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> since() {
        return since.asOptional();
    }

    /**
     * The {@code step} property.
     *
     * @return the value, never null
     */
    public NextStep step() {
        return Utils.required(step, "step");
    }

    /**
     * Who must act.
     *
     * @return the value, never null
     */
    public List<Assignee> who() {
        return Utils.required(who, "who");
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
        InboxItem that = (InboxItem) o;
        return Objects.equals(approval, that.approval)
                && Objects.equals(change, that.change)
                && Objects.equals(failingExamples, that.failingExamples)
                && Objects.equals(from, that.from)
                && Objects.equals(kind, that.kind)
                && Objects.equals(mine, that.mine)
                && Objects.equals(productId, that.productId)
                && Objects.equals(productName, that.productName)
                && Objects.equals(release, that.release)
                && Objects.equals(since, that.since)
                && Objects.equals(step, that.step)
                && Objects.equals(who, that.who)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approval,
                change,
                failingExamples,
                from,
                kind,
                mine,
                productId,
                productName,
                release,
                since,
                step,
                who,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InboxItem{"
                + "approval="
                + approval
                + ", change="
                + change
                + ", failingExamples="
                + failingExamples
                + ", from="
                + from
                + ", kind="
                + kind
                + ", mine="
                + mine
                + ", productId="
                + productId
                + ", productName="
                + productName
                + ", release="
                + release
                + ", since="
                + since
                + ", step="
                + step
                + ", who="
                + who
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InboxItem}. */
    public static final class Builder {
        private JsonField<InboxApproval> approval = JsonField.missing();
        private JsonField<InboxChange> change = JsonField.missing();
        private JsonField<Integer> failingExamples = JsonField.missing();
        private JsonField<UUID> from = JsonField.missing();
        private InboxKind kind;
        private Boolean mine;
        private UUID productId;
        private String productName;
        private JsonField<ReleaseRef> release = JsonField.missing();
        private JsonField<OffsetDateTime> since = JsonField.missing();
        private NextStep step;
        private List<Assignee> who;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code approval} property.
         *
         * @param approval the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder approval(InboxApproval approval) {
            this.approval = JsonField.ofNullable(approval);
            return this;
        }

        /**
         * The {@code change} property.
         *
         * @param change the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder change(InboxChange change) {
            this.change = JsonField.ofNullable(change);
            return this;
        }

        /**
         * The Examples failing, on a <code>failing</code> row about the product's Spec.
         *
         * @param failingExamples the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failingExamples(Integer failingExamples) {
            this.failingExamples = JsonField.ofNullable(failingExamples);
            return this;
        }

        /**
         * The person whose step asked for it (who submitted, who put it on Staging…); absent when
         * nothing records one.
         *
         * @param from the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder from(UUID from) {
            this.from = JsonField.ofNullable(from);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(InboxKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The caller is among them.
         *
         * @param mine the value
         * @return this builder
         */
        public Builder mine(Boolean mine) {
            this.mine = mine;
            return this;
        }

        /**
         * The {@code product_id} property.
         *
         * @param productId the value
         * @return this builder
         */
        public Builder productId(UUID productId) {
            this.productId = productId;
            return this;
        }

        /**
         * The {@code product_name} property.
         *
         * @param productName the value
         * @return this builder
         */
        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        /**
         * The {@code release} property.
         *
         * @param release the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder release(ReleaseRef release) {
            this.release = JsonField.ofNullable(release);
            return this;
        }

        /**
         * Since when it waits; absent when nothing records it.
         *
         * @param since the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = JsonField.ofNullable(since);
            return this;
        }

        /**
         * The {@code step} property.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(NextStep step) {
            this.step = step;
            return this;
        }

        /**
         * Who must act.
         *
         * @param who the value
         * @return this builder
         */
        public Builder who(List<Assignee> who) {
            this.who = Utils.mutableList(who);
            return this;
        }

        /**
         * Adds an item to {@code who}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWhoItem(Assignee item) {
            if (this.who == null) {
                this.who = new ArrayList<>();
            }
            this.who.add(item);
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
         * The {@code InboxItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InboxItem build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(mine, "mine");
            Utils.checkRequired(productId, "product_id");
            Utils.checkRequired(productName, "product_name");
            Utils.checkRequired(step, "step");
            Utils.checkRequired(who, "who");
            return new InboxItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code InboxItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InboxItem fromJson(String json) {
        return Utils.parse(json, InboxItem.class);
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
