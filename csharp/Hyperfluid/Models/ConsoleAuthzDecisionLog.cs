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
/// Structured projection of a **control-plane** (console) authorization decision,
/// distilled from the raw OPA decision log for <c>console/authz/decision</c>. This is
/// the <c>event</c> payload stored for the <c>console_authz_decision</c> audit-log type and
/// rendered by the audit-log UI.
/// </summary>
/// <remarks>
/// <c>organization_id</c> is the trusted scoping key (set by the PEP from the
/// authenticated request, never the client). Per-org isolation on read relies on
/// it: the read path filters <c>WHERE organization_id = $1</c> after an <c>is_viewer</c>
/// check, so a correctly-attributed org here is what prevents cross-org leakage.
/// </remarks>
public sealed partial record ConsoleAuthzDecisionLog
{
    /// <summary>
    /// The requested action key, e.g. <c>secret:create</c>.
    /// </summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>
    /// The decision outcome — <c>true</c> = allowed, <c>false</c> = denied.
    /// </summary>
    [JsonPropertyName("allow")]
    public required bool Allow { get; init; }

    /// <summary>The <c>client_id</c> property.</summary>
    [JsonPropertyName("client_id")]
    public string? ClientId { get; init; }

    /// <summary>The <c>decision_id</c> property.</summary>
    [JsonPropertyName("decision_id")]
    public required string DecisionId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// "user" | "service_account" | "unknown".
    /// </summary>
    [JsonPropertyName("principal_kind")]
    public required string PrincipalKind { get; init; }

    /// <summary>
    /// Canonical resource name the request targeted, <c>hrn:&lt;org&gt;:&lt;type&gt;:&lt;id&gt;</c>.
    /// </summary>
    [JsonPropertyName("resource_hrn")]
    public required string ResourceHrn { get; init; }

    /// <summary>
    /// The <c>&lt;id&gt;</c> segment of the HRN (empty for collection/type-level requests).
    /// </summary>
    [JsonPropertyName("resource_id")]
    public string? ResourceId { get; init; }

    /// <summary>
    /// The <c>&lt;resource_type&gt;</c> half of the action key, e.g. <c>secret</c>.
    /// </summary>
    [JsonPropertyName("resource_type")]
    public string? ResourceType { get; init; }

    /// <summary>The <c>span_id</c> property.</summary>
    [JsonPropertyName("span_id")]
    public string? SpanId { get; init; }

    /// <summary>
    /// The principal's OPA subject (a user's OIDC <c>sub</c>, or a service account's
    /// <c>client_id</c>).
    /// </summary>
    [JsonPropertyName("subject")]
    public required string Subject { get; init; }

    /// <summary>The <c>trace_id</c> property.</summary>
    [JsonPropertyName("trace_id")]
    public string? TraceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ConsoleAuthzDecisionLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Allow, other.Allow)
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(DecisionId, other.DecisionId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PrincipalKind, other.PrincipalKind)
        && global::Hyperfluid.Equality.Equal(ResourceHrn, other.ResourceHrn)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(SpanId, other.SpanId)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(TraceId, other.TraceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Allow));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceHrn));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(SpanId));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(TraceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
