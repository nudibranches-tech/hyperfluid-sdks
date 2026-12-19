// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CodeSessionResponse</c> object.</summary>
public sealed partial record CodeSessionResponse
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public required CodeSessionAccessDto Access { get; init; }

    /// <summary>The <c>activity</c> property.</summary>
    [JsonPropertyName("activity")]
    public CodeSessionActivityDto? Activity { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>environment</c> property.</summary>
    [JsonPropertyName("environment")]
    public CodeSessionEnvironmentDto? Environment { get; init; }

    /// <summary>
    /// When the organization's retention rule deletes the session if nothing
    /// happens in it; absent when sessions are kept.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>
    /// The id of the session this one forks, while it is registered.
    /// </summary>
    [JsonPropertyName("forked_from")]
    public Guid? ForkedFrom { get; init; }

    /// <summary>
    /// The console id. For an <c>unregistered</c> session, the CR's uid: no
    /// per-session route takes it.
    /// </summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The caller owns the session.
    /// </summary>
    [JsonPropertyName("is_owner")]
    public required bool IsOwner { get; init; }

    /// <summary>
    /// Last prompt, answer or resume; the creation time before any.
    /// </summary>
    [JsonPropertyName("last_activity_at")]
    public required DateTimeOffset LastActivityAt { get; init; }

    /// <summary>
    /// The CR name (<c>cs-…</c>).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>owner</c> property.</summary>
    [JsonPropertyName("owner")]
    public required CodeOwnerDto Owner { get; init; }

    /// <summary>The <c>permission_mode</c> property.</summary>
    [JsonPropertyName("permission_mode")]
    public required CodePermissionModeDto PermissionMode { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required CodeSessionPhaseDto Phase { get; init; }

    /// <summary>
    /// Sandbox profile name; absent = the built-in Default.
    /// </summary>
    [JsonPropertyName("profile")]
    public string? Profile { get; init; }

    /// <summary>The <c>purpose</c> property.</summary>
    [JsonPropertyName("purpose")]
    public required CodeSessionPurposeDto Purpose { get; init; }

    /// <summary>
    /// In the order of the spec; the first is the primary one. Empty = a
    /// scratch sandbox.
    /// </summary>
    [JsonPropertyName("repositories")]
    public required IReadOnlyList<CodeRepositoryDto> Repositories { get; init; }

    /// <summary>
    /// The session was put to sleep (an idle sleep is <c>phase</c> only).
    /// </summary>
    [JsonPropertyName("suspended")]
    public required bool Suspended { get; init; }

    /// <summary>
    /// Why it sleeps: <c>user</c>, <c>running_limit</c> (the owner started or woke
    /// another one past their running-session cap), <c>owner_removed</c>, or
    /// <c>idle</c> (its idle timer, <c>suspended</c> false).
    /// </summary>
    [JsonPropertyName("suspended_reason")]
    public string? SuspendedReason { get; init; }

    /// <summary>
    /// The title, or the first line of the first prompt.
    /// </summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>title_source</c> property.</summary>
    [JsonPropertyName("title_source")]
    public required CodeTitleSourceDto TitleSource { get; init; }

    /// <summary>The <c>unregistered</c> property.</summary>
    [JsonPropertyName("unregistered")]
    public CodeUnregisteredDto? Unregistered { get; init; }

    /// <summary>The <c>visibility</c> property.</summary>
    [JsonPropertyName("visibility")]
    public required CodeVisibilityDto Visibility { get; init; }

    /// <summary>
    /// Prompts that will never be delivered (out of attempts, or refused by
    /// a rule), kept until the queue's 72-hour sweep.
    /// </summary>
    [JsonPropertyName("failed_prompts")]
    public required long FailedPrompts { get; init; }

    /// <summary>
    /// Status detail from the operator (why a session failed…).
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Default model of the session, <c>&lt;provider&gt;/&lt;model&gt;</c>.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// Prompts waiting for the sandbox to be ready.
    /// </summary>
    [JsonPropertyName("queued_prompts")]
    public required long QueuedPrompts { get; init; }

    /// <summary>
    /// A retry was requested and the operator has not acted on it yet (for at
    /// most two minutes): the phase still shows the failure.
    /// </summary>
    [JsonPropertyName("retry_pending")]
    public required bool RetryPending { get; init; }

    /// <summary>The <c>setup</c> property.</summary>
    [JsonPropertyName("setup")]
    public CodeSetupDto? Setup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeSessionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(Activity, other.Activity)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Environment, other.Environment)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(ForkedFrom, other.ForkedFrom)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsOwner, other.IsOwner)
        && global::Hyperfluid.Equality.Equal(LastActivityAt, other.LastActivityAt)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Owner, other.Owner)
        && global::Hyperfluid.Equality.Equal(PermissionMode, other.PermissionMode)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(Purpose, other.Purpose)
        && global::Hyperfluid.Equality.Equal(Repositories, other.Repositories)
        && global::Hyperfluid.Equality.Equal(Suspended, other.Suspended)
        && global::Hyperfluid.Equality.Equal(SuspendedReason, other.SuspendedReason)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(TitleSource, other.TitleSource)
        && global::Hyperfluid.Equality.Equal(Unregistered, other.Unregistered)
        && global::Hyperfluid.Equality.Equal(Visibility, other.Visibility)
        && global::Hyperfluid.Equality.Equal(FailedPrompts, other.FailedPrompts)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(QueuedPrompts, other.QueuedPrompts)
        && global::Hyperfluid.Equality.Equal(RetryPending, other.RetryPending)
        && global::Hyperfluid.Equality.Equal(Setup, other.Setup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(Activity));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Environment));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ForkedFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsOwner));
        hash.Add(global::Hyperfluid.Equality.Hash(LastActivityAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Owner));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(Purpose));
        hash.Add(global::Hyperfluid.Equality.Hash(Repositories));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspended));
        hash.Add(global::Hyperfluid.Equality.Hash(SuspendedReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(TitleSource));
        hash.Add(global::Hyperfluid.Equality.Hash(Unregistered));
        hash.Add(global::Hyperfluid.Equality.Hash(Visibility));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedPrompts));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(QueuedPrompts));
        hash.Add(global::Hyperfluid.Equality.Hash(RetryPending));
        hash.Add(global::Hyperfluid.Equality.Hash(Setup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
