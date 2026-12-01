// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>S3GatewayDecisionLog</c> object.</summary>
public sealed partial record S3GatewayDecisionLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>The <c>allow</c> property.</summary>
    [JsonPropertyName("allow")]
    public required bool Allow { get; init; }

    /// <summary>The <c>backend_id</c> property.</summary>
    [JsonPropertyName("backend_id")]
    public required string BackendId { get; init; }

    /// <summary>The <c>backend_kind</c> property.</summary>
    [JsonPropertyName("backend_kind")]
    public required string BackendKind { get; init; }

    /// <summary>The <c>backend_status</c> property.</summary>
    [JsonPropertyName("backend_status")]
    public long? BackendStatus { get; init; }

    /// <summary>The <c>bucket</c> property.</summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>The <c>copy_source</c> property.</summary>
    [JsonPropertyName("copy_source")]
    public IReadOnlyDictionary<string, JsonNode>? CopySource { get; init; }

    /// <summary>The <c>decision_id</c> property.</summary>
    [JsonPropertyName("decision_id")]
    public required string DecisionId { get; init; }

    /// <summary>The <c>delete_keys</c> property.</summary>
    [JsonPropertyName("delete_keys")]
    public IReadOnlyList<string>? DeleteKeys { get; init; }

    /// <summary>The <c>denied_keys</c> property.</summary>
    [JsonPropertyName("denied_keys")]
    public required IReadOnlyList<string> DeniedKeys { get; init; }

    /// <summary>
    /// The subset of <c>versions</c> a multi-delete's policy refused.
    /// </summary>
    [JsonPropertyName("denied_versions")]
    public IReadOnlyList<S3VersionedKey>? DeniedVersions { get; init; }

    /// <summary>
    /// <c>gateway.session.login</c>: the login of the SFTP session the decision belongs to.
    /// </summary>
    [JsonPropertyName("login")]
    public string? Login { get; init; }

    /// <summary>The <c>object</c> property.</summary>
    [JsonPropertyName("object")]
    public string? Object { get; init; }

    /// <summary>The <c>obligations</c> property.</summary>
    [JsonPropertyName("obligations")]
    public required IReadOnlyDictionary<string, JsonNode> Obligations { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public required string Outcome { get; init; }

    /// <summary>The <c>prefix</c> property.</summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>
    /// <c>input.request.protocol</c>: <c>sftp</c> for a decision of the SFTP front; on an S3
    /// record <c>s3</c>, or absent from a gateway that predates the SFTP front.
    /// </summary>
    [JsonPropertyName("protocol")]
    public string? Protocol { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>
    /// The Object Lock state the request asked for (<c>mode</c>, <c>retain_until</c>,
    /// <c>retain_days</c>, <c>legal_hold</c>), as s0 put it in the input: present on a
    /// retention or legal-hold request and on a write carrying the inline
    /// lock headers, so the record names the hold or the period.
    /// </summary>
    [JsonPropertyName("requested_retention")]
    public IReadOnlyDictionary<string, JsonNode>? RequestedRetention { get; init; }

    /// <summary>
    /// <c>gateway.session.session_id</c>: joins the decision to its [<c>SftpSessionEventLog</c>] rows.
    /// </summary>
    [JsonPropertyName("session_id")]
    public string? SessionId { get; init; }

    /// <summary>
    /// <c>gateway.session.sftp_op</c>: the SFTP request (<c>OPEN</c>, <c>RENAME</c>…).
    /// </summary>
    [JsonPropertyName("sftp_op")]
    public string? SftpOp { get; init; }

    /// <summary>The <c>span_id</c> property.</summary>
    [JsonPropertyName("span_id")]
    public string? SpanId { get; init; }

    /// <summary>The <c>subject</c> property.</summary>
    [JsonPropertyName("subject")]
    public required string Subject { get; init; }

    /// <summary>The <c>tenant</c> property.</summary>
    [JsonPropertyName("tenant")]
    public required string Tenant { get; init; }

    /// <summary>The <c>trace_id</c> property.</summary>
    [JsonPropertyName("trace_id")]
    public string? TraceId { get; init; }

    /// <summary>
    /// The (key, version) pairs a versioned delete named.
    /// </summary>
    [JsonPropertyName("versions")]
    public IReadOnlyList<S3VersionedKey>? Versions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(S3GatewayDecisionLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Allow, other.Allow)
        && global::Hyperfluid.Equality.Equal(BackendId, other.BackendId)
        && global::Hyperfluid.Equality.Equal(BackendKind, other.BackendKind)
        && global::Hyperfluid.Equality.Equal(BackendStatus, other.BackendStatus)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(CopySource, other.CopySource)
        && global::Hyperfluid.Equality.Equal(DecisionId, other.DecisionId)
        && global::Hyperfluid.Equality.Equal(DeleteKeys, other.DeleteKeys)
        && global::Hyperfluid.Equality.Equal(DeniedKeys, other.DeniedKeys)
        && global::Hyperfluid.Equality.Equal(DeniedVersions, other.DeniedVersions)
        && global::Hyperfluid.Equality.Equal(Login, other.Login)
        && global::Hyperfluid.Equality.Equal(Object, other.Object)
        && global::Hyperfluid.Equality.Equal(Obligations, other.Obligations)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(Protocol, other.Protocol)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RequestedRetention, other.RequestedRetention)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(SftpOp, other.SftpOp)
        && global::Hyperfluid.Equality.Equal(SpanId, other.SpanId)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(TraceId, other.TraceId)
        && global::Hyperfluid.Equality.Equal(Versions, other.Versions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Allow));
        hash.Add(global::Hyperfluid.Equality.Hash(BackendId));
        hash.Add(global::Hyperfluid.Equality.Hash(BackendKind));
        hash.Add(global::Hyperfluid.Equality.Hash(BackendStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(CopySource));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionId));
        hash.Add(global::Hyperfluid.Equality.Hash(DeleteKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(DeniedKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(DeniedVersions));
        hash.Add(global::Hyperfluid.Equality.Hash(Login));
        hash.Add(global::Hyperfluid.Equality.Hash(Object));
        hash.Add(global::Hyperfluid.Equality.Hash(Obligations));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Protocol));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedRetention));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(SftpOp));
        hash.Add(global::Hyperfluid.Equality.Hash(SpanId));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(TraceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Versions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
