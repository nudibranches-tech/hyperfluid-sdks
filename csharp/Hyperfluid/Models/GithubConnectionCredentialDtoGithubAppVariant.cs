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
/// GitHub App installation — org scope needs only
/// <c>Self-hosted runners: read &amp; write</c> + <c>Metadata: read</c>.
/// </summary>
public sealed partial record GithubConnectionCredentialDtoGithubAppVariant
{
    /// <summary>
    /// App id (or client id) as shown on the App's settings page.
    /// </summary>
    [JsonPropertyName("app_id")]
    public required string AppId { get; init; }

    /// <summary>
    /// **Optional.** The installation this connection is pinned to.
    /// </summary>
    /// <remarks>
    /// Left out, Hyperfluid asks GitHub (<c>GET /app/installations</c>, signed
    /// with the key below) and fills it in — which is the whole point: the
    /// installation id is otherwise a number the user has to dig out of
    /// the tail of a <c>…/settings/installations/&lt;id&gt;</c> URL. It is only
    /// required when the App is installed on more than one account, and
    /// the 400 in that case names every candidate with its id.
    /// </remarks>
    [JsonPropertyName("installation_id")]
    public string? InstallationId { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public string Kind { get; init; } = "github_app";

    /// <summary>
    /// PEM-encoded App private key.
    /// </summary>
    [JsonPropertyName("private_key")]
    public required string PrivateKey { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GithubConnectionCredentialDtoGithubAppVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppId, other.AppId)
        && global::Hyperfluid.Equality.Equal(InstallationId, other.InstallationId)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(PrivateKey, other.PrivateKey)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppId));
        hash.Add(global::Hyperfluid.Equality.Hash(InstallationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(PrivateKey));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
