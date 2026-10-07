// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A security decision log entry for the audit log system.
/// </summary>
/// <remarks>
/// This is the data payload stored in the <c>event</c> JSONB column of the <c>audit_logs</c> table.
/// </remarks>
public sealed partial record SecurityDecisionLog
{
    /// <summary>
    /// Client IP address.
    /// </summary>
    [JsonPropertyName("client_ip")]
    public string? ClientIp { get; init; }

    /// <summary>
    /// Data dock being accessed.
    /// </summary>
    [JsonPropertyName("data_dock_id")]
    public Guid? DataDockId { get; init; }

    /// <summary>The <c>decision</c> property.</summary>
    [JsonPropertyName("decision")]
    public required SecurityDecision Decision { get; init; }

    /// <summary>
    /// Human-readable reason for the decision (especially for denials).
    /// </summary>
    [JsonPropertyName("decision_reason")]
    public string? DecisionReason { get; init; }

    /// <summary>
    /// Contextual restrictions that were evaluated.
    /// </summary>
    [JsonPropertyName("evaluated_restrictions")]
    public IReadOnlyList<RestrictionEvaluationResult>? EvaluatedRestrictions { get; init; }

    /// <summary>
    /// Security switches state at decision time.
    /// </summary>
    [JsonPropertyName("evaluated_switches")]
    public required IReadOnlyDictionary<string, JsonNode> EvaluatedSwitches { get; init; }

    /// <summary>
    /// Operation being performed (e.g., "SelectFromColumns", "InsertIntoTable").
    /// </summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>
    /// SHA256 hash of the query for grouping similar queries.
    /// </summary>
    [JsonPropertyName("query_hash")]
    public string? QueryHash { get; init; }

    /// <summary>
    /// Correlation ID for distributed tracing.
    /// </summary>
    [JsonPropertyName("request_id")]
    public Guid? RequestId { get; init; }

    /// <summary>
    /// Full path to the resource (e.g., "catalog.schema.table.column").
    /// </summary>
    [JsonPropertyName("resource_path")]
    public required string ResourcePath { get; init; }

    /// <summary>The <c>resource_type</c> property.</summary>
    [JsonPropertyName("resource_type")]
    public required SecurityResourceType ResourceType { get; init; }

    /// <summary>
    /// User agent string.
    /// </summary>
    [JsonPropertyName("user_agent")]
    public string? UserAgent { get; init; }

    /// <summary>
    /// Snapshot of user context at decision time (attributes, clearance, etc.).
    /// </summary>
    [JsonPropertyName("user_context")]
    public required IReadOnlyDictionary<string, JsonNode> UserContext { get; init; }

    /// <summary>
    /// User identifier (email or OAuth ID).
    /// </summary>
    [JsonPropertyName("user_id")]
    public required string UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SecurityDecisionLog? other) =>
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
