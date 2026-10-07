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
/// Request to set all attributes for a user (replaces existing).
/// </summary>
public sealed partial record SetUserAttributesRequest
{
    /// <summary>
    /// List of attributes in <c>namespace::value</c> format.
    /// Example: <c>["region::occitanie", "department::sales"]</c>
    /// </summary>
    /// <remarks>
    /// Repeats are collapsed, so the limit applies to distinct attributes. The
    /// namespaces <c>role</c>, <c>email</c>, <c>email_domain</c> and <c>client_id</c> are reserved —
    /// the authorization bundles derive keys of those names from the principal's
    /// own identity and roles, so an attribute using one is refused.
    /// </remarks>
    [JsonPropertyName("attributes")]
    public required IReadOnlyList<string> Attributes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetUserAttributesRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attributes, other.Attributes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attributes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
