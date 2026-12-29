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
/// One record of an MCP gateway call.
/// </summary>
public sealed partial record McpGatewayCallLog
{
    /// <summary>
    /// The user a personal key acts for (<c>users.id</c>).
    /// </summary>
    [JsonPropertyName("acts_for_user_id")]
    public Guid? ActsForUserId { get; init; }

    /// <summary>
    /// HMAC-SHA256 of the forwarded bytes' SHA-256, under the organization's key.
    /// </summary>
    [JsonPropertyName("body_hmac")]
    public string? BodyHmac { get; init; }

    /// <summary>The <c>bytes_in</c> property.</summary>
    [JsonPropertyName("bytes_in")]
    public required long BytesIn { get; init; }

    /// <summary>The <c>bytes_out</c> property.</summary>
    [JsonPropertyName("bytes_out")]
    public required long BytesOut { get; init; }

    /// <summary>The <c>call_id</c> property.</summary>
    [JsonPropertyName("call_id")]
    public required Guid CallId { get; init; }

    /// <summary>The <c>credential</c> property.</summary>
    [JsonPropertyName("credential")]
    public required AuditCredential Credential { get; init; }

    /// <summary>The <c>data_tags</c> property.</summary>
    [JsonPropertyName("data_tags")]
    public required IReadOnlyList<string> DataTags { get; init; }

    /// <summary>
    /// SHA-256 of the approved tool definition.
    /// </summary>
    [JsonPropertyName("definition_hash")]
    public string? DefinitionHash { get; init; }

    /// <summary>The <c>duration_ms</c> property.</summary>
    [JsonPropertyName("duration_ms")]
    public long? DurationMs { get; init; }

    /// <summary>
    /// The catalog entry the server comes from.
    /// </summary>
    [JsonPropertyName("entry")]
    public string? Entry { get; init; }

    /// <summary>The <c>operation</c> property.</summary>
    [JsonPropertyName("operation")]
    public required McpOperation Operation { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public CallOutcome? Outcome { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required AuditPhase Phase { get; init; }

    /// <summary>The <c>protocol_version</c> property.</summary>
    [JsonPropertyName("protocol_version")]
    public string? ProtocolVersion { get; init; }

    /// <summary>
    /// A short machine-readable reason when the call did not succeed.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>
    /// Derived from the organization, the call and the phase: writing the same
    /// moment of the same call twice leaves one record.
    /// </summary>
    [JsonPropertyName("record_id")]
    public required Guid RecordId { get; init; }

    /// <summary>
    /// How many identical refusals the record stands for; 1 otherwise.
    /// </summary>
    [JsonPropertyName("repeated")]
    public required int Repeated { get; init; }

    /// <summary>The <c>required_certifications</c> property.</summary>
    [JsonPropertyName("required_certifications")]
    public required IReadOnlyList<string> RequiredCertifications { get; init; }

    /// <summary>
    /// <c>&lt;server&gt;</c>, or <c>&lt;server&gt;/&lt;tool&gt;</c>.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>server</c> property.</summary>
    [JsonPropertyName("server")]
    public required string Server { get; init; }

    /// <summary>The <c>tool</c> property.</summary>
    [JsonPropertyName("tool")]
    public string? Tool { get; init; }

    /// <summary>The <c>upstream_host</c> property.</summary>
    [JsonPropertyName("upstream_host")]
    public string? UpstreamHost { get; init; }

    /// <summary>The <c>upstream_status</c> property.</summary>
    [JsonPropertyName("upstream_status")]
    public int? UpstreamStatus { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpGatewayCallLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActsForUserId, other.ActsForUserId)
        && global::Hyperfluid.Equality.Equal(BodyHmac, other.BodyHmac)
        && global::Hyperfluid.Equality.Equal(BytesIn, other.BytesIn)
        && global::Hyperfluid.Equality.Equal(BytesOut, other.BytesOut)
        && global::Hyperfluid.Equality.Equal(CallId, other.CallId)
        && global::Hyperfluid.Equality.Equal(Credential, other.Credential)
        && global::Hyperfluid.Equality.Equal(DataTags, other.DataTags)
        && global::Hyperfluid.Equality.Equal(DefinitionHash, other.DefinitionHash)
        && global::Hyperfluid.Equality.Equal(DurationMs, other.DurationMs)
        && global::Hyperfluid.Equality.Equal(Entry, other.Entry)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ProtocolVersion, other.ProtocolVersion)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RecordId, other.RecordId)
        && global::Hyperfluid.Equality.Equal(Repeated, other.Repeated)
        && global::Hyperfluid.Equality.Equal(RequiredCertifications, other.RequiredCertifications)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Server, other.Server)
        && global::Hyperfluid.Equality.Equal(Tool, other.Tool)
        && global::Hyperfluid.Equality.Equal(UpstreamHost, other.UpstreamHost)
        && global::Hyperfluid.Equality.Equal(UpstreamStatus, other.UpstreamStatus)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActsForUserId));
        hash.Add(global::Hyperfluid.Equality.Hash(BodyHmac));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesIn));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesOut));
        hash.Add(global::Hyperfluid.Equality.Hash(CallId));
        hash.Add(global::Hyperfluid.Equality.Hash(Credential));
        hash.Add(global::Hyperfluid.Equality.Hash(DataTags));
        hash.Add(global::Hyperfluid.Equality.Hash(DefinitionHash));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Entry));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ProtocolVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RecordId));
        hash.Add(global::Hyperfluid.Equality.Hash(Repeated));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Server));
        hash.Add(global::Hyperfluid.Equality.Hash(Tool));
        hash.Add(global::Hyperfluid.Equality.Hash(UpstreamHost));
        hash.Add(global::Hyperfluid.Equality.Hash(UpstreamStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
