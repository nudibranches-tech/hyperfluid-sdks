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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateAiAgentRequest {
    @JsonProperty("budgets")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentBudgetsDto> budgets = JsonField.missing();

    @JsonProperty("context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> context = JsonField.missing();

    @JsonProperty("data_sources")
    private List<AiAgentDataSourceDto> dataSources;

    @JsonProperty("decisions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentDecisionsDto> decisions = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("desired_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentDesiredStateDto> desiredState = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("inference")
    private AiAgentInferenceDto inference;

    @JsonProperty("interfaces")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> interfaces = JsonField.missing();

    @JsonProperty("mail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentMailDto> mail = JsonField.missing();

    @JsonProperty("mission")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> mission = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("question_set")
    private List<String> questionSet;

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("speciality")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> speciality = JsonField.missing();

    @JsonProperty("subagent_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subagentOf = JsonField.missing();

    @JsonProperty("system_prompt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> systemPrompt = JsonField.missing();

    @JsonProperty("tools")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tools = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateAiAgentRequest() {}

    private CreateAiAgentRequest(Builder builder) {
        this.budgets = builder.budgets;
        this.context = builder.context;
        this.dataSources = Utils.copyList(builder.dataSources);
        this.decisions = builder.decisions;
        this.description = builder.description;
        this.desiredState = builder.desiredState;
        this.harborId = builder.harborId;
        this.inference = builder.inference;
        this.interfaces = builder.interfaces.map(Utils::copyList);
        this.mail = builder.mail;
        this.mission = builder.mission;
        this.name = builder.name;
        this.questionSet = Utils.copyList(builder.questionSet);
        this.serviceAccountId = builder.serviceAccountId;
        this.speciality = builder.speciality;
        this.subagentOf = builder.subagentOf;
        this.systemPrompt = builder.systemPrompt;
        this.tools = builder.tools.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateAiAgentRequest}.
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
        builder.budgets = budgets;
        builder.context = context;
        builder.dataSources = Utils.mutableList(dataSources);
        builder.decisions = decisions;
        builder.description = description;
        builder.desiredState = desiredState;
        builder.harborId = harborId;
        builder.inference = inference;
        builder.interfaces = interfaces.map(Utils::mutableList);
        builder.mail = mail;
        builder.mission = mission;
        builder.name = name;
        builder.questionSet = Utils.mutableList(questionSet);
        builder.serviceAccountId = serviceAccountId;
        builder.speciality = speciality;
        builder.subagentOf = subagentOf;
        builder.systemPrompt = systemPrompt;
        builder.tools = tools.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code budgets} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentBudgetsDto> budgets() {
        return budgets.asOptional();
    }

    /**
     * Extra context appended to the system prompt.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> context() {
        return context.asOptional();
    }

    /**
     * Data docks the agent may read.
     *
     * @return the value, empty when unset
     */
    public Optional<List<AiAgentDataSourceDto>> dataSources() {
        return Optional.ofNullable(dataSources);
    }

    /**
     * The {@code decisions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentDecisionsDto> decisions() {
        return decisions.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code desired_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentDesiredStateDto> desiredState() {
        return desiredState.asOptional();
    }

    /**
     * Harbor (environment) the agent belongs to. Must be in the path org.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code inference} property.
     *
     * @return the value, never null
     */
    public AiAgentInferenceDto inference() {
        return Utils.required(inference, "inference");
    }

    /**
     * Interfaces the agent is reachable from. Defaults to ["web"].
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> interfaces() {
        return interfaces.asOptional();
    }

    /**
     * The {@code mail} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentMailDto> mail() {
        return mail.asOptional();
    }

    /**
     * The user's own instructions for a CAPABILITY, layered on top of the catalogue preamble in
     * <code>system_prompt</code> — which, for a capability, is the console's rather than the
     * user's. Kept separate so the runtime composes the two in a fixed order and user text cannot
     * contradict the tool subset the capability was given (#3477).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> mission() {
        return mission.asOptional();
    }

    /**
     * Agent name (unique within the organization; slugified for the CR name).
     *
     * <p>Optional for a CAPABILITY: a request naming <code>subagent_of</code> and a <code>
     * speciality</code> the platform offers is named <code>
     * "&lt;agent name&gt; &lt;capability name&gt;"</code>, so what a capability is called does not
     * depend on which client created it. Required for anything else.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * Intent-extraction question set.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> questionSet() {
        return Optional.ofNullable(questionSet);
    }

    /**
     * Hyperfluid Service-Account entity id the agent authenticates as. Must be viewer-scoped.
     * Optional at creation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * What this agent is for, and what a routing agent matches a question against: <code>routing
     * </code>, <code>platform-ops</code>, <code>data-sql</code>, <code>documents</code>, or a value
     * of your own. Omit for an unspecialized agent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> speciality() {
        return speciality.asOptional();
    }

    /**
     * The routing agent this one answers for, by CR name. Omit for a standalone agent. A subagent
     * must declare a speciality and cannot have a mailbox.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subagentOf() {
        return subagentOf.asOptional();
    }

    /**
     * System prompt injected at the start of every agent run.
     *
     * <p>Optional when <code>speciality</code> names a capability the platform offers: it is then
     * filled from that capability's catalogue preamble. A preamble is deliberately not a client's
     * to send — it is measured against the runtime, and a second copy in a client is a second copy
     * to keep in step. <code>routing</code> still requires one: a router's prompt IS the user's own
     * mission.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> systemPrompt() {
        return systemPrompt.asOptional();
    }

    /**
     * Tools the agent may use: <code>ask_sender</code>, <code>hfctl</code> (all commands) or <code>
     * hfctl:&lt;command&gt;</code>. An empty array means every tool and command.
     *
     * <p>Omitting the field — which is not the same as sending <code>[]</code> — takes the subset
     * the <code>speciality</code> comes with: the capability's own from the catalogue, or <code>
     * ask_sender</code> + <code>ask_subagent</code> for <code>routing</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tools() {
        return tools.asOptional();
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
        CreateAiAgentRequest that = (CreateAiAgentRequest) o;
        return Objects.equals(budgets, that.budgets)
                && Objects.equals(context, that.context)
                && Objects.equals(dataSources, that.dataSources)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(description, that.description)
                && Objects.equals(desiredState, that.desiredState)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(inference, that.inference)
                && Objects.equals(interfaces, that.interfaces)
                && Objects.equals(mail, that.mail)
                && Objects.equals(mission, that.mission)
                && Objects.equals(name, that.name)
                && Objects.equals(questionSet, that.questionSet)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(speciality, that.speciality)
                && Objects.equals(subagentOf, that.subagentOf)
                && Objects.equals(systemPrompt, that.systemPrompt)
                && Objects.equals(tools, that.tools)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                budgets,
                context,
                dataSources,
                decisions,
                description,
                desiredState,
                harborId,
                inference,
                interfaces,
                mail,
                mission,
                name,
                questionSet,
                serviceAccountId,
                speciality,
                subagentOf,
                systemPrompt,
                tools,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateAiAgentRequest{"
                + "budgets="
                + budgets
                + ", context="
                + context
                + ", dataSources="
                + dataSources
                + ", decisions="
                + decisions
                + ", description="
                + description
                + ", desiredState="
                + desiredState
                + ", harborId="
                + harborId
                + ", inference="
                + inference
                + ", interfaces="
                + interfaces
                + ", mail="
                + mail
                + ", mission="
                + mission
                + ", name="
                + name
                + ", questionSet="
                + questionSet
                + ", serviceAccountId="
                + serviceAccountId
                + ", speciality="
                + speciality
                + ", subagentOf="
                + subagentOf
                + ", systemPrompt="
                + systemPrompt
                + ", tools="
                + tools
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateAiAgentRequest}. */
    public static final class Builder {
        private JsonField<AiAgentBudgetsDto> budgets = JsonField.missing();
        private JsonField<String> context = JsonField.missing();
        private List<AiAgentDataSourceDto> dataSources;
        private JsonField<AiAgentDecisionsDto> decisions = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<AiAgentDesiredStateDto> desiredState = JsonField.missing();
        private UUID harborId;
        private AiAgentInferenceDto inference;
        private JsonField<List<String>> interfaces = JsonField.missing();
        private JsonField<AiAgentMailDto> mail = JsonField.missing();
        private JsonField<String> mission = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private List<String> questionSet;
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private JsonField<String> speciality = JsonField.missing();
        private JsonField<String> subagentOf = JsonField.missing();
        private JsonField<String> systemPrompt = JsonField.missing();
        private JsonField<List<String>> tools = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code budgets} property.
         *
         * @param budgets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder budgets(AiAgentBudgetsDto budgets) {
            this.budgets = JsonField.ofNullable(budgets);
            return this;
        }

        /**
         * Extra context appended to the system prompt.
         *
         * @param context the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder context(String context) {
            this.context = JsonField.ofNullable(context);
            return this;
        }

        /**
         * Data docks the agent may read.
         *
         * @param dataSources the value
         * @return this builder
         */
        public Builder dataSources(List<AiAgentDataSourceDto> dataSources) {
            this.dataSources = Utils.mutableList(dataSources);
            return this;
        }

        /**
         * Adds an item to {@code data_sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataSourcesItem(AiAgentDataSourceDto item) {
            if (this.dataSources == null) {
                this.dataSources = new ArrayList<>();
            }
            this.dataSources.add(item);
            return this;
        }

        /**
         * The {@code decisions} property.
         *
         * @param decisions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisions(AiAgentDecisionsDto decisions) {
            this.decisions = JsonField.ofNullable(decisions);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code desired_state} property.
         *
         * @param desiredState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder desiredState(AiAgentDesiredStateDto desiredState) {
            this.desiredState = JsonField.ofNullable(desiredState);
            return this;
        }

        /**
         * Harbor (environment) the agent belongs to. Must be in the path org.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code inference} property.
         *
         * @param inference the value
         * @return this builder
         */
        public Builder inference(AiAgentInferenceDto inference) {
            this.inference = inference;
            return this;
        }

        /**
         * Interfaces the agent is reachable from. Defaults to ["web"].
         *
         * @param interfaces the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder interfaces(List<String> interfaces) {
            this.interfaces = JsonField.ofNullable(Utils.mutableList(interfaces));
            return this;
        }

        /**
         * Adds an item to {@code interfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInterfacesItem(String item) {
            List<String> items = this.interfaces.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.interfaces = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code mail} property.
         *
         * @param mail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mail(AiAgentMailDto mail) {
            this.mail = JsonField.ofNullable(mail);
            return this;
        }

        /**
         * The user's own instructions for a CAPABILITY, layered on top of the catalogue preamble in
         * <code>system_prompt</code> — which, for a capability, is the console's rather than the
         * user's. Kept separate so the runtime composes the two in a fixed order and user text
         * cannot contradict the tool subset the capability was given (#3477).
         *
         * @param mission the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mission(String mission) {
            this.mission = JsonField.ofNullable(mission);
            return this;
        }

        /**
         * Agent name (unique within the organization; slugified for the CR name).
         *
         * <p>Optional for a CAPABILITY: a request naming <code>subagent_of</code> and a <code>
         * speciality</code> the platform offers is named <code>
         * "&lt;agent name&gt; &lt;capability name&gt;"</code>, so what a capability is called does
         * not depend on which client created it. Required for anything else.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * Intent-extraction question set.
         *
         * @param questionSet the value
         * @return this builder
         */
        public Builder questionSet(List<String> questionSet) {
            this.questionSet = Utils.mutableList(questionSet);
            return this;
        }

        /**
         * Adds an item to {@code question_set}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addQuestionSetItem(String item) {
            if (this.questionSet == null) {
                this.questionSet = new ArrayList<>();
            }
            this.questionSet.add(item);
            return this;
        }

        /**
         * Hyperfluid Service-Account entity id the agent authenticates as. Must be viewer-scoped.
         * Optional at creation.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * What this agent is for, and what a routing agent matches a question against: <code>
         * routing</code>, <code>platform-ops</code>, <code>data-sql</code>, <code>documents</code>,
         * or a value of your own. Omit for an unspecialized agent.
         *
         * @param speciality the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder speciality(String speciality) {
            this.speciality = JsonField.ofNullable(speciality);
            return this;
        }

        /**
         * The routing agent this one answers for, by CR name. Omit for a standalone agent. A
         * subagent must declare a speciality and cannot have a mailbox.
         *
         * @param subagentOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subagentOf(String subagentOf) {
            this.subagentOf = JsonField.ofNullable(subagentOf);
            return this;
        }

        /**
         * System prompt injected at the start of every agent run.
         *
         * <p>Optional when <code>speciality</code> names a capability the platform offers: it is
         * then filled from that capability's catalogue preamble. A preamble is deliberately not a
         * client's to send — it is measured against the runtime, and a second copy in a client is a
         * second copy to keep in step. <code>routing</code> still requires one: a router's prompt
         * IS the user's own mission.
         *
         * @param systemPrompt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder systemPrompt(String systemPrompt) {
            this.systemPrompt = JsonField.ofNullable(systemPrompt);
            return this;
        }

        /**
         * Tools the agent may use: <code>ask_sender</code>, <code>hfctl</code> (all commands) or
         * <code>hfctl:&lt;command&gt;</code>. An empty array means every tool and command.
         *
         * <p>Omitting the field — which is not the same as sending <code>[]</code> — takes the
         * subset the <code>speciality</code> comes with: the capability's own from the catalogue,
         * or <code>ask_sender</code> + <code>ask_subagent</code> for <code>routing</code>.
         *
         * @param tools the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tools(List<String> tools) {
            this.tools = JsonField.ofNullable(Utils.mutableList(tools));
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(String item) {
            List<String> items = this.tools.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tools = JsonField.ofNullable(items);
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
         * The {@code CreateAiAgentRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateAiAgentRequest build() {
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(inference, "inference");
            return new CreateAiAgentRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateAiAgentRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateAiAgentRequest fromJson(String json) {
        return Utils.parse(json, CreateAiAgentRequest.class);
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
