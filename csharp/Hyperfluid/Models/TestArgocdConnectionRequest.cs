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
/// A connection to test. Empty: the stored connection. Otherwise the fields
/// given replace the stored ones; the stored token is used only when the
/// address, root path and CA are those it was saved for.
/// </summary>
public sealed partial record TestArgocdConnectionRequest
{
    /// <summary>The <c>ca_pem</c> property.</summary>
    [JsonPropertyName("ca_pem")]
    public string? CaPem { get; init; }

    /// <summary>The <c>destination_server</c> property.</summary>
    [JsonPropertyName("destination_server")]
    public string? DestinationServer { get; init; }

    /// <summary>The <c>project</c> property.</summary>
    [JsonPropertyName("project")]
    public string? Project { get; init; }

    /// <summary>The <c>token</c> property.</summary>
    [JsonPropertyName("token")]
    public string? Token { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public string? Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TestArgocdConnectionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CaPem, other.CaPem)
        && global::Hyperfluid.Equality.Equal(DestinationServer, other.DestinationServer)
        && global::Hyperfluid.Equality.Equal(Project, other.Project)
        && global::Hyperfluid.Equality.Equal(Token, other.Token)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CaPem));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationServer));
        hash.Add(global::Hyperfluid.Equality.Hash(Project));
        hash.Add(global::Hyperfluid.Equality.Hash(Token));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
