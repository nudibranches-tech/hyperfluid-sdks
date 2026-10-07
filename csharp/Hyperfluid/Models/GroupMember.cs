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
/// One member of a [<c>Group</c>]: a polymorphic principal (a user or a service
/// account), keyed the same way <c>grants</c> keys a principal. Carries the
/// principal's human-readable name so the management UI can list members without
/// an N+1 lookup.
/// </summary>
public sealed partial record GroupMember
{
    /// <summary>The <c>principal_id</c> property.</summary>
    [JsonPropertyName("principal_id")]
    public required Guid PrincipalId { get; init; }

    /// <summary>
    /// A user's email or a service account's name (falls back to the id).
    /// </summary>
    [JsonPropertyName("principal_name")]
    public required string PrincipalName { get; init; }

    /// <summary>
    /// <c>"user"</c> | <c>"service_account"</c>.
    /// </summary>
    [JsonPropertyName("principal_type")]
    public required string PrincipalType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GroupMember? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PrincipalId, other.PrincipalId)
        && global::Hyperfluid.Equality.Equal(PrincipalName, other.PrincipalName)
        && global::Hyperfluid.Equality.Equal(PrincipalType, other.PrincipalType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalId));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalName));
        hash.Add(global::Hyperfluid.Equality.Hash(PrincipalType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
