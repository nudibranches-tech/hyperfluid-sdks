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
/// The body of <c>POST …/bluewarp-sessions</c>. The two names are read as text so
/// a value outside the enums answers its pinned code (<c>DESKTOP_CLIENT_UNSUPPORTED</c>,
/// <c>DESKTOP_KEY_INVALID</c>) at its place in the check order.
/// </summary>
public sealed partial record OpenVirtualDesktopBluewarpSessionBody
{
    /// <summary>The <c>client</c> property.</summary>
    [JsonPropertyName("client")]
    public required BluewarpClientKind Client { get; init; }

    /// <summary>The <c>key_algorithm</c> property.</summary>
    [JsonPropertyName("key_algorithm")]
    public required BluewarpKeyAlgorithm KeyAlgorithm { get; init; }

    /// <summary>
    /// base64url (no padding) of SHA-256 of the raw public key: 43 characters.
    /// </summary>
    [JsonPropertyName("key_thumbprint")]
    public required string KeyThumbprint { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OpenVirtualDesktopBluewarpSessionBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Client, other.Client)
        && global::Hyperfluid.Equality.Equal(KeyAlgorithm, other.KeyAlgorithm)
        && global::Hyperfluid.Equality.Equal(KeyThumbprint, other.KeyThumbprint)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Client));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyAlgorithm));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyThumbprint));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
