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
/// One place a stored <c>GithubConnection</c> can register a runner pool, as GitHub
/// itself reports it.
/// </summary>
/// <remarks>
/// This is what makes the pool-create form self-filling: <c>login</c> is the value
/// <c>scope</c> needs, and <c>installation_id</c> is the number the user used to copy out
/// of an installation settings URL by hand.
/// </remarks>
public sealed partial record GithubConnectionTarget
{
    /// <summary>
    /// Whether the credential really carries runner-management rights here.
    /// </summary>
    /// <remarks>
    /// For an App, derived from the installation's permissions
    /// (<c>organization_self_hosted_runners: write</c>, or the broader
    /// <c>administration: write</c>) — a <c>false</c> here is why a pool would otherwise
    /// come up and then fail to register. For a PAT this is <c>true</c> by
    /// assumption: GitHub does not report a token's scopes on these endpoints.
    /// </remarks>
    [JsonPropertyName("can_manage_runners")]
    public required bool CanManageRunners { get; init; }

    /// <summary>
    /// The App installation id backing this target. Always set for a
    /// <c>github_app</c> connection (and always the one the connection is pinned
    /// to); always <c>null</c> for a <c>pat</c> connection, which has no installation.
    /// </summary>
    [JsonPropertyName("installation_id")]
    public long? InstallationId { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required GithubConnectionTargetKind Kind { get; init; }

    /// <summary>
    /// Organization or user login, e.g. <c>nudibranches-tech</c>. Validated against
    /// the GitHub login character set before being echoed.
    /// </summary>
    [JsonPropertyName("login")]
    public required string Login { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GithubConnectionTarget? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanManageRunners, other.CanManageRunners)
        && global::Hyperfluid.Equality.Equal(InstallationId, other.InstallationId)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Login, other.Login)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanManageRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(InstallationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Login));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
