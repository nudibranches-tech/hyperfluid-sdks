// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateAiAgentRequest</c> object.</summary>
public sealed partial record CreateAiAgentRequest
{
    /// <summary>The <c>budgets</c> property.</summary>
    [JsonPropertyName("budgets")]
    public AiAgentBudgetsDto? Budgets { get; init; }

    /// <summary>
    /// Extra context appended to the system prompt.
    /// </summary>
    [JsonPropertyName("context")]
    public string? Context { get; init; }

    /// <summary>
    /// Data docks the agent may read.
    /// </summary>
    [JsonPropertyName("data_sources")]
    public IReadOnlyList<AiAgentDataSourceDto>? DataSources { get; init; }

    /// <summary>The <c>decisions</c> property.</summary>
    [JsonPropertyName("decisions")]
    public AiAgentDecisionsDto? Decisions { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>desired_state</c> property.</summary>
    [JsonPropertyName("desired_state")]
    public AiAgentDesiredStateDto? DesiredState { get; init; }

    /// <summary>
    /// Harbor (environment) the agent belongs to. Must be in the path org.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>inference</c> property.</summary>
    [JsonPropertyName("inference")]
    public required AiAgentInferenceDto Inference { get; init; }

    /// <summary>
    /// Interfaces the agent is reachable from. Defaults to ["web"].
    /// </summary>
    [JsonPropertyName("interfaces")]
    public IReadOnlyList<string>? Interfaces { get; init; }

    /// <summary>The <c>mail</c> property.</summary>
    [JsonPropertyName("mail")]
    public AiAgentMailDto? Mail { get; init; }

    /// <summary>
    /// The user's own instructions for a CAPABILITY, layered on top of the catalogue
    /// preamble in <c>system_prompt</c> — which, for a capability, is the console's rather
    /// than the user's. Kept separate so the runtime composes the two in a fixed order
    /// and user text cannot contradict the tool subset the capability was given (#3477).
    /// </summary>
    [JsonPropertyName("mission")]
    public string? Mission { get; init; }

    /// <summary>
    /// Agent name (unique within the organization; slugified for the CR name).
    /// </summary>
    /// <remarks>
    /// Optional for a CAPABILITY: a request naming <c>subagent_of</c> and a <c>speciality</c>
    /// the platform offers is named <c>"&lt;agent name&gt; &lt;capability name&gt;"</c>, so what a
    /// capability is called does not depend on which client created it. Required for
    /// anything else.
    /// </remarks>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>
    /// Intent-extraction question set.
    /// </summary>
    [JsonPropertyName("question_set")]
    public IReadOnlyList<string>? QuestionSet { get; init; }

    /// <summary>
    /// Hyperfluid Service-Account entity id the agent authenticates as. Must
    /// be viewer-scoped. Optional at creation.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>
    /// What this agent is for, and what a routing agent matches a question
    /// against: <c>routing</c>, <c>platform-ops</c>, <c>data-sql</c>, <c>documents</c>, or a value of
    /// your own. Omit for an unspecialized agent.
    /// </summary>
    [JsonPropertyName("speciality")]
    public string? Speciality { get; init; }

    /// <summary>
    /// The routing agent this one answers for, by CR name. Omit for a standalone
    /// agent. A subagent must declare a speciality and cannot have a mailbox.
    /// </summary>
    [JsonPropertyName("subagent_of")]
    public string? SubagentOf { get; init; }

    /// <summary>
    /// System prompt injected at the start of every agent run.
    /// </summary>
    /// <remarks>
    /// Optional when <c>speciality</c> names a capability the platform offers: it is then
    /// filled from that capability's catalogue preamble. A preamble is deliberately
    /// not a client's to send — it is measured against the runtime, and a second copy
    /// in a client is a second copy to keep in step. <c>routing</c> still requires one:
    /// a router's prompt IS the user's own mission.
    /// </remarks>
    [JsonPropertyName("system_prompt")]
    public string? SystemPrompt { get; init; }

    /// <summary>
    /// Tools the agent may use: <c>ask_sender</c>, <c>hfctl</c> (all commands) or
    /// <c>hfctl:&lt;command&gt;</c>. An empty array means every tool and command.
    /// </summary>
    /// <remarks>
    /// Omitting the field — which is not the same as sending <c>[]</c> — takes the subset
    /// the <c>speciality</c> comes with: the capability's own from the catalogue, or
    /// <c>ask_sender</c> + <c>ask_subagent</c> for <c>routing</c>.
    /// </remarks>
    [JsonPropertyName("tools")]
    public IReadOnlyList<string>? Tools { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateAiAgentRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Budgets, other.Budgets)
        && global::Hyperfluid.Equality.Equal(Context, other.Context)
        && global::Hyperfluid.Equality.Equal(DataSources, other.DataSources)
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DesiredState, other.DesiredState)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Inference, other.Inference)
        && global::Hyperfluid.Equality.Equal(Interfaces, other.Interfaces)
        && global::Hyperfluid.Equality.Equal(Mail, other.Mail)
        && global::Hyperfluid.Equality.Equal(Mission, other.Mission)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(QuestionSet, other.QuestionSet)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(Speciality, other.Speciality)
        && global::Hyperfluid.Equality.Equal(SubagentOf, other.SubagentOf)
        && global::Hyperfluid.Equality.Equal(SystemPrompt, other.SystemPrompt)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Budgets));
        hash.Add(global::Hyperfluid.Equality.Hash(Context));
        hash.Add(global::Hyperfluid.Equality.Hash(DataSources));
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DesiredState));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Inference));
        hash.Add(global::Hyperfluid.Equality.Hash(Interfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(Mail));
        hash.Add(global::Hyperfluid.Equality.Hash(Mission));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(QuestionSet));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(Speciality));
        hash.Add(global::Hyperfluid.Equality.Hash(SubagentOf));
        hash.Add(global::Hyperfluid.Equality.Hash(SystemPrompt));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
