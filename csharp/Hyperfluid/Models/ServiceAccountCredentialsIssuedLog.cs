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
/// Audit payload for a service account's credentials taken or renewed. The
/// enclosing request's <c>oauth_id</c> is the caller's Keycloak subject.
/// </summary>
/// <remarks>
/// Never carries the secret: only who took which account's.
/// </remarks>
public sealed partial record ServiceAccountCredentialsIssuedLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required ServiceAccountCredentialsAction Action { get; init; }

    /// <summary>
    /// The caller as <c>&lt;kind&gt;:&lt;console id&gt;</c> (<c>user:&lt;uuid&gt;</c>,
    /// <c>service_account:&lt;uuid&gt;</c>), the way a service link names its creator.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The service account whose credentials were taken or renewed.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public required Guid ServiceAccountId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccountCredentialsIssuedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
