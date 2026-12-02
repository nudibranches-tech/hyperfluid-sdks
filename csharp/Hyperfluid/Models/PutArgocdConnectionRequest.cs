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
/// The connection to save. <c>token</c> and <c>ca_pem</c> are write-only: the API never
/// returns them. A token is required when the address, root path or CA
/// changes: the stored one only goes to the Argo CD it was saved for.
/// </summary>
public sealed partial record PutArgocdConnectionRequest
{
    /// <summary>
    /// PEM certificates added to the roots the console trusts for this Argo CD
    /// (at most 16 KiB). Omitted: the stored CA is kept while the address is
    /// unchanged; an empty string removes it.
    /// </summary>
    [JsonPropertyName("ca_pem")]
    public string? CaPem { get; init; }

    /// <summary>
    /// The cluster the applications deploy to, as Argo CD names it (a server
    /// URL or a cluster name). Unset: Argo CD's own cluster, <c>in-cluster</c>.
    /// </summary>
    [JsonPropertyName("destination_server")]
    public string? DestinationServer { get; init; }

    /// <summary>
    /// The AppProject the token is scoped to.
    /// </summary>
    [JsonPropertyName("project")]
    public required string Project { get; init; }

    /// <summary>
    /// The project role token. Omitted: the stored token is kept.
    /// </summary>
    [JsonPropertyName("token")]
    public string? Token { get; init; }

    /// <summary>
    /// <c>https://host[:port][/rootpath]</c>, a DNS name.
    /// </summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PutArgocdConnectionRequest? other) =>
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
