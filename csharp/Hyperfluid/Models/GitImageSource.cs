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
/// A repository file (<c>hyperfluid.toml</c>) that declares the app's image.
/// </summary>
/// <remarks>
/// Every optional field is a platform default when absent, resolved at
/// reconcile and never written into the spec.
/// </remarks>
public sealed partial record GitImageSource
{
    /// <summary>
    /// API base URL of a self-hosted provider (GitHub Enterprise, self-managed
    /// GitLab, external Forgejo). Absent means the provider's public host, or
    /// the organization's own Forgejo.
    /// </summary>
    [JsonPropertyName("baseUrl")]
    public string? BaseUrl { get; init; }

    /// <summary>
    /// Key of the <c>[containers.&lt;key&gt;]</c> entry this app reads. Absent means the
    /// ContainerApp's name.
    /// </summary>
    [JsonPropertyName("container")]
    public string? Container { get; init; }

    /// <summary>The <c>credential</c> property.</summary>
    [JsonPropertyName("credential")]
    public required SecretManagerRef Credential { get; init; }

    /// <summary>
    /// Seconds between two checks, at least 300. Absent means 300.
    /// </summary>
    [JsonPropertyName("intervalSeconds")]
    public int? IntervalSeconds { get; init; }

    /// <summary>
    /// Path of the file in the repository. Absent means <c>hyperfluid.toml</c>.
    /// </summary>
    [JsonPropertyName("path")]
    public string? Path { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public required GitProvider Provider { get; init; }

    /// <summary>The <c>ref</c> property.</summary>
    [JsonPropertyName("ref")]
    public GitRef? Ref { get; init; }

    /// <summary>
    /// Repository path on the provider, e.g. <c>acme/orders-api</c> (GitLab: the
    /// full group path).
    /// </summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>The <c>syncPolicy</c> property.</summary>
    [JsonPropertyName("syncPolicy")]
    public SyncPolicy? SyncPolicy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GitImageSource? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseUrl, other.BaseUrl)
        && global::Hyperfluid.Equality.Equal(Container, other.Container)
        && global::Hyperfluid.Equality.Equal(Credential, other.Credential)
        && global::Hyperfluid.Equality.Equal(IntervalSeconds, other.IntervalSeconds)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(Ref, other.Ref)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(SyncPolicy, other.SyncPolicy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BaseUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Container));
        hash.Add(global::Hyperfluid.Equality.Hash(Credential));
        hash.Add(global::Hyperfluid.Equality.Hash(IntervalSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(Ref));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(SyncPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
