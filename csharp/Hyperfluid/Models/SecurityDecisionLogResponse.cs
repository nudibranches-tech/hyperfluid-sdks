// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SecurityDecisionLogResponse</c> object.</summary>
public sealed partial record SecurityDecisionLogResponse
{
    /// <summary>The <c>client_ip</c> property.</summary>
    [JsonPropertyName("client_ip")]
    public string? ClientIp { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public Guid? DataDockId { get; init; }

    /// <summary>The <c>decision</c> property.</summary>
    [JsonPropertyName("decision")]
    public required string Decision { get; init; }

    /// <summary>The <c>decision_reason</c> property.</summary>
    [JsonPropertyName("decision_reason")]
    public string? DecisionReason { get; init; }

    /// <summary>The <c>evaluated_restrictions</c> property.</summary>
    [JsonPropertyName("evaluated_restrictions")]
    public JsonNode? EvaluatedRestrictions { get; init; }

    /// <summary>The <c>evaluated_switches</c> property.</summary>
    [JsonPropertyName("evaluated_switches")]
    public required JsonNode EvaluatedSwitches { get; init; }

    /// <summary>The <c>operation</c> property.</summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>The <c>query_hash</c> property.</summary>
    [JsonPropertyName("query_hash")]
    public string? QueryHash { get; init; }

    /// <summary>The <c>request_id</c> property.</summary>
    [JsonPropertyName("request_id")]
    public Guid? RequestId { get; init; }

    /// <summary>The <c>resource_path</c> property.</summary>
    [JsonPropertyName("resource_path")]
    public required string ResourcePath { get; init; }

    /// <summary>The <c>resource_type</c> property.</summary>
    [JsonPropertyName("resource_type")]
    public required string ResourceType { get; init; }

    /// <summary>The <c>user_agent</c> property.</summary>
    [JsonPropertyName("user_agent")]
    public string? UserAgent { get; init; }

    /// <summary>The <c>user_context</c> property.</summary>
    [JsonPropertyName("user_context")]
    public required JsonNode UserContext { get; init; }

    /// <summary>The <c>user_id</c> property.</summary>
    [JsonPropertyName("user_id")]
    public required string UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SecurityDecisionLogResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientIp, other.ClientIp)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Decision, other.Decision)
        && global::Hyperfluid.Equality.Equal(DecisionReason, other.DecisionReason)
        && global::Hyperfluid.Equality.Equal(EvaluatedRestrictions, other.EvaluatedRestrictions)
        && global::Hyperfluid.Equality.Equal(EvaluatedSwitches, other.EvaluatedSwitches)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(QueryHash, other.QueryHash)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(ResourcePath, other.ResourcePath)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(UserAgent, other.UserAgent)
        && global::Hyperfluid.Equality.Equal(UserContext, other.UserContext)
        && global::Hyperfluid.Equality.Equal(UserId, other.UserId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientIp));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Decision));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionReason));
        hash.Add(global::Hyperfluid.Equality.Hash(EvaluatedRestrictions));
        hash.Add(global::Hyperfluid.Equality.Hash(EvaluatedSwitches));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryHash));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourcePath));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(UserAgent));
        hash.Add(global::Hyperfluid.Equality.Hash(UserContext));
        hash.Add(global::Hyperfluid.Equality.Hash(UserId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
