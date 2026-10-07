// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SignComputeDockSshKeyResponse</c> object.</summary>
public sealed partial record SignComputeDockSshKeyResponse
{
    /// <summary>
    /// The signed OpenSSH user certificate (<c>ssh-...-cert-v01@openssh.com ...</c>),
    /// to be written next to the caller's private key as <c>*-cert.pub</c>.
    /// </summary>
    [JsonPropertyName("certificate")]
    public required string Certificate { get; init; }

    /// <summary>
    /// The single principal the certificate is valid for — derived from the
    /// authenticated caller, never from the request.
    /// </summary>
    [JsonPropertyName("principal")]
    public required string Principal { get; init; }

    /// <summary>
    /// Certificate lifetime in seconds (3h). The certificate cannot be renewed.
    /// </summary>
    [JsonPropertyName("ttl_seconds")]
    public required int TtlSeconds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SignComputeDockSshKeyResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Certificate, other.Certificate)
        && global::Hyperfluid.Equality.Equal(Principal, other.Principal)
        && global::Hyperfluid.Equality.Equal(TtlSeconds, other.TtlSeconds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Certificate));
        hash.Add(global::Hyperfluid.Equality.Hash(Principal));
        hash.Add(global::Hyperfluid.Equality.Hash(TtlSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
