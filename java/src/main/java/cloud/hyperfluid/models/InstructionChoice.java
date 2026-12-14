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
 * One way the Builder offers to go ("Use the institute's model"), with what it would need approved.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructionChoice {
    @JsonProperty("approvals")
    private List<NeededApproval> approvals;

    @JsonProperty("instruction")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> instruction = JsonField.missing();

    @JsonProperty("label")
    private String label;

    @JsonProperty("later")
    private Boolean later;

    @JsonProperty("needs")
    private List<ChoiceNeed> needs;

    @JsonProperty("verdict")
    private List<String> verdict;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructionChoice() {}

    private InstructionChoice(Builder builder) {
        this.approvals = Utils.copyList(builder.approvals);
        this.instruction = builder.instruction;
        this.label = builder.label;
        this.later = builder.later;
        this.needs = Utils.copyList(builder.needs);
        this.verdict = Utils.copyList(builder.verdict);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructionChoice}.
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
        builder.approvals = Utils.mutableList(approvals);
        builder.instruction = instruction;
        builder.label = label;
        builder.later = later;
        builder.needs = Utils.mutableList(needs);
        builder.verdict = Utils.mutableList(verdict);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An estimate: the approvals the resources in <code>needs</code> would add to the version's
     * under the catalog's rules, as they read now; empty: none expected. The gate of "Put in use"
     * reads the version the instruction actually writes.
     *
     * @return the value, never null
     */
    public List<NeededApproval> approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * The instruction it sends to the Builder, word for word, as picking it sends it: show it
     * before the person picks. Absent for a "not now" choice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> instruction() {
        return instruction.asOptional();
    }

    /**
     * A few words the person picks it by.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * Leave it for a later version: nothing changes now.
     *
     * @return the value, never null
     */
    public Boolean later() {
        return Utils.required(later, "later");
    }

    /**
     * The resources it would add, as the Builder said; what its instruction ends up writing may
     * differ.
     *
     * @return the value, never null
     */
    public List<ChoiceNeed> needs() {
        return Utils.required(needs, "needs");
    }

    /**
     * The same estimate in the requester's words ("Needs the administrators: Apps that use an AI
     * model are checked by the administrators."); empty: no approval expected.
     *
     * @return the value, never null
     */
    public List<String> verdict() {
        return Utils.required(verdict, "verdict");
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
        InstructionChoice that = (InstructionChoice) o;
        return Objects.equals(approvals, that.approvals)
                && Objects.equals(instruction, that.instruction)
                && Objects.equals(label, that.label)
                && Objects.equals(later, that.later)
                && Objects.equals(needs, that.needs)
                && Objects.equals(verdict, that.verdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                approvals, instruction, label, later, needs, verdict, additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructionChoice{"
                + "approvals="
                + approvals
                + ", instruction="
                + instruction
                + ", label="
                + label
                + ", later="
                + later
                + ", needs="
                + needs
                + ", verdict="
                + verdict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructionChoice}. */
    public static final class Builder {
        private List<NeededApproval> approvals;
        private JsonField<String> instruction = JsonField.missing();
        private String label;
        private Boolean later;
        private List<ChoiceNeed> needs;
        private List<String> verdict;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An estimate: the approvals the resources in <code>needs</code> would add to the version's
         * under the catalog's rules, as they read now; empty: none expected. The gate of "Put in
         * use" reads the version the instruction actually writes.
         *
         * @param approvals the value
         * @return this builder
         */
        public Builder approvals(List<NeededApproval> approvals) {
            this.approvals = Utils.mutableList(approvals);
            return this;
        }

        /**
         * Adds an item to {@code approvals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApprovalsItem(NeededApproval item) {
            if (this.approvals == null) {
                this.approvals = new ArrayList<>();
            }
            this.approvals.add(item);
            return this;
        }

        /**
         * The instruction it sends to the Builder, word for word, as picking it sends it: show it
         * before the person picks. Absent for a "not now" choice.
         *
         * @param instruction the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder instruction(String instruction) {
            this.instruction = JsonField.ofNullable(instruction);
            return this;
        }

        /**
         * A few words the person picks it by.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * Leave it for a later version: nothing changes now.
         *
         * @param later the value
         * @return this builder
         */
        public Builder later(Boolean later) {
            this.later = later;
            return this;
        }

        /**
         * The resources it would add, as the Builder said; what its instruction ends up writing may
         * differ.
         *
         * @param needs the value
         * @return this builder
         */
        public Builder needs(List<ChoiceNeed> needs) {
            this.needs = Utils.mutableList(needs);
            return this;
        }

        /**
         * Adds an item to {@code needs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeedsItem(ChoiceNeed item) {
            if (this.needs == null) {
                this.needs = new ArrayList<>();
            }
            this.needs.add(item);
            return this;
        }

        /**
         * The same estimate in the requester's words ("Needs the administrators: Apps that use an
         * AI model are checked by the administrators."); empty: no approval expected.
         *
         * @param verdict the value
         * @return this builder
         */
        public Builder verdict(List<String> verdict) {
            this.verdict = Utils.mutableList(verdict);
            return this;
        }

        /**
         * Adds an item to {@code verdict}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVerdictItem(String item) {
            if (this.verdict == null) {
                this.verdict = new ArrayList<>();
            }
            this.verdict.add(item);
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
         * The {@code InstructionChoice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructionChoice build() {
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(later, "later");
            Utils.checkRequired(needs, "needs");
            Utils.checkRequired(verdict, "verdict");
            return new InstructionChoice(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructionChoice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructionChoice fromJson(String json) {
        return Utils.parse(json, InstructionChoice.class);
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
