// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>WorkstationScmCredentialHealth</c> object.</summary>
public sealed partial record WorkstationScmCredentialHealth
{
    /// <summary>
    /// The caller may rotate the token of this secret in place.
    /// </summary>
    [JsonPropertyName("can_rotate_in_place")]
    public required bool CanRotateInPlace { get; init; }

    /// <summary>
    /// When the oldest part of this answer was computed.
    /// </summary>
    [JsonPropertyName("checked_at")]
    public required DateTimeOffset CheckedAt { get; init; }

    /// <summary>The <c>credential</c> property.</summary>
    [JsonPropertyName("credential")]
    public ScmCredentialCheck? Credential { get; init; }

    /// <summary>The <c>pod</c> property.</summary>
    [JsonPropertyName("pod")]
    public ScmPodCheck? Pod { get; init; }

    /// <summary>
    /// <c>github</c> | <c>gitlab</c> | <c>forgejo</c>.
    /// </summary>
    [JsonPropertyName("provider")]
    public required string Provider { get; init; }

    /// <summary>
    /// The operator applied the last refresh request.
    /// </summary>
    [JsonPropertyName("refresh_observed")]
    public required bool RefreshObserved { get; init; }

    /// <summary>The <c>refresh_requested_at</c> property.</summary>
    [JsonPropertyName("refresh_requested_at")]
    public DateTimeOffset? RefreshRequestedAt { get; init; }

    /// <summary>
    /// A category, never a message from the forge, when the last re-mint failed.
    /// The workstation keeps the token it had.
    /// </summary>
    [JsonPropertyName("remint_error")]
    public string? RemintError { get; init; }

    /// <summary>
    /// The operator handled the last re-mint request (it may have failed: see
    /// <c>remint_error</c>).
    /// </summary>
    [JsonPropertyName("remint_observed")]
    public required bool RemintObserved { get; init; }

    /// <summary>
    /// When the last re-mint of a minted token was requested.
    /// </summary>
    [JsonPropertyName("remint_requested_at")]
    public DateTimeOffset? RemintRequestedAt { get; init; }

    /// <summary>
    /// The operator recreated the pod for the last restart request.
    /// </summary>
    [JsonPropertyName("restart_observed")]
    public required bool RestartObserved { get; init; }

    /// <summary>
    /// When the last pod restart ("Restart to apply") was requested.
    /// </summary>
    [JsonPropertyName("restart_requested_at")]
    public DateTimeOffset? RestartRequestedAt { get; init; }

    /// <summary>The <c>scm_secret_id</c> property.</summary>
    [JsonPropertyName("scm_secret_id")]
    public Guid? ScmSecretId { get; init; }

    /// <summary>
    /// Workstations of the organization bound to the secret. A count only,
    /// never names.
    /// </summary>
    [JsonPropertyName("secret_bound_workstations")]
    public int? SecretBoundWorkstations { get; init; }

    /// <summary>The <c>secret_name</c> property.</summary>
    [JsonPropertyName("secret_name")]
    public string? SecretName { get; init; }

    /// <summary>The <c>secret_scope</c> property.</summary>
    [JsonPropertyName("secret_scope")]
    public ScmSecretScope? SecretScope { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required ScmCredentialSource Source { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required ScmCredentialState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationScmCredentialHealth? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanRotateInPlace, other.CanRotateInPlace)
        && global::Hyperfluid.Equality.Equal(CheckedAt, other.CheckedAt)
        && global::Hyperfluid.Equality.Equal(Credential, other.Credential)
        && global::Hyperfluid.Equality.Equal(Pod, other.Pod)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(RefreshObserved, other.RefreshObserved)
        && global::Hyperfluid.Equality.Equal(RefreshRequestedAt, other.RefreshRequestedAt)
        && global::Hyperfluid.Equality.Equal(RemintError, other.RemintError)
        && global::Hyperfluid.Equality.Equal(RemintObserved, other.RemintObserved)
        && global::Hyperfluid.Equality.Equal(RemintRequestedAt, other.RemintRequestedAt)
        && global::Hyperfluid.Equality.Equal(RestartObserved, other.RestartObserved)
        && global::Hyperfluid.Equality.Equal(RestartRequestedAt, other.RestartRequestedAt)
        && global::Hyperfluid.Equality.Equal(ScmSecretId, other.ScmSecretId)
        && global::Hyperfluid.Equality.Equal(SecretBoundWorkstations, other.SecretBoundWorkstations)
        && global::Hyperfluid.Equality.Equal(SecretName, other.SecretName)
        && global::Hyperfluid.Equality.Equal(SecretScope, other.SecretScope)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanRotateInPlace));
        hash.Add(global::Hyperfluid.Equality.Hash(CheckedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Credential));
        hash.Add(global::Hyperfluid.Equality.Hash(Pod));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshObserved));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshRequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RemintError));
        hash.Add(global::Hyperfluid.Equality.Hash(RemintObserved));
        hash.Add(global::Hyperfluid.Equality.Hash(RemintRequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RestartObserved));
        hash.Add(global::Hyperfluid.Equality.Hash(RestartRequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ScmSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretBoundWorkstations));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretScope));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
