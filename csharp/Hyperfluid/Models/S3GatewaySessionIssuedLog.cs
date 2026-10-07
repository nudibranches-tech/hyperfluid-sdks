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
/// Never add <c>SecretAccessKey</c> or <c>SessionToken</c> here — the same line
/// <c>outbound::sts_service::redact::SECRET_ELEMENTS</c> draws.
/// </summary>
public sealed partial record S3GatewaySessionIssuedLog
{
    /// <summary>The <c>access_key_id</c> property.</summary>
    [JsonPropertyName("access_key_id")]
    public required string AccessKeyId { get; init; }

    /// <summary>The <c>endpoint</c> property.</summary>
    [JsonPropertyName("endpoint")]
    public required string Endpoint { get; init; }

    /// <summary>
    /// RFC 3339 UTC, as reported by the gateway.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public string? ExpiresAt { get; init; }

    /// <summary>
    /// <c>user</c> or <c>service_account</c>, spelled exactly as the gateway spells them.
    /// </summary>
    [JsonPropertyName("principal_type")]
    public required string PrincipalType { get; init; }

    /// <summary>
    /// The harbor slug, named <c>resource_id</c> so the audit-log API's existing <c>resource_id</c>
    /// filter (<c>event-&gt;'data'-&gt;&gt;'resource_id'</c>) reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// The prefixed bundle subject key (<c>user:&lt;oidc sub&gt;</c> / <c>sa:&lt;keycloak client id&gt;</c>),
    /// as the gateway's decision records key it.
    /// </summary>
    [JsonPropertyName("subject_key")]
    public required string SubjectKey { get; init; }

    /// <summary>The <c>tenant</c> property.</summary>
    [JsonPropertyName("tenant")]
    public required string Tenant { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(S3GatewaySessionIssuedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessKeyId, other.AccessKeyId)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(SubjectKey, other.SubjectKey)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(SubjectKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
