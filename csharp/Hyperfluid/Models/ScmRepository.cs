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
/// A repository the user can pick to clone into a dev-workstation.
/// </summary>
public sealed partial record ScmRepository
{
    /// <summary>
    /// HTTPS clone URL, ready to use as the workstation's <c>repo_url</c>. Built
    /// server-side from an origin the console validated — github.com for a
    /// GitHub credential, the credential's own instance for GitLab — because a
    /// self-managed GitLab is only knowable from the credential, and because
    /// this string decides what a workstation fetches and offers its token to.
    /// </summary>
    [JsonPropertyName("clone_url")]
    public required string CloneUrl { get; init; }

    /// <summary>
    /// Default branch — pre-fills the branch picker as a sensible starting point.
    /// </summary>
    [JsonPropertyName("default_branch")]
    public required string DefaultBranch { get; init; }

    /// <summary>
    /// Short description for the picker subtitle, if the SCM has one.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Canonical path identifier: <c>owner/name</c> on GitHub, and the full
    /// <c>group/subgroup/project</c> path on GitLab, where namespaces nest. Pass it
    /// back verbatim as the <c>repo</c> parameter of the branches endpoint.
    /// </summary>
    [JsonPropertyName("full_name")]
    public required string FullName { get; init; }

    /// <summary>
    /// Browsable URL on the forge the credential points at, behind the picker's
    /// open-in-a-new-tab link.
    /// </summary>
    [JsonPropertyName("html_url")]
    public required string HtmlUrl { get; init; }

    /// <summary>The <c>private</c> property.</summary>
    [JsonPropertyName("private")]
    public required bool Private { get; init; }

    /// <summary>
    /// ISO-8601 timestamp of the last push, used to sort and label the picker
    /// rows ("Updated 3 days ago").
    /// </summary>
    [JsonPropertyName("updated_at")]
    public required string UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScmRepository? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CloneUrl, other.CloneUrl)
        && global::Hyperfluid.Equality.Equal(DefaultBranch, other.DefaultBranch)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(FullName, other.FullName)
        && global::Hyperfluid.Equality.Equal(HtmlUrl, other.HtmlUrl)
        && global::Hyperfluid.Equality.Equal(Private, other.Private)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CloneUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultBranch));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(FullName));
        hash.Add(global::Hyperfluid.Equality.Hash(HtmlUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Private));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
