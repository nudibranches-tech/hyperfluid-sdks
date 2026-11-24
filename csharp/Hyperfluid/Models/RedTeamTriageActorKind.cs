// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who wrote a triage event: a member, a run, or the platform's sweep.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamTriageActorKind>))]
public readonly partial record struct RedTeamTriageActorKind(string Value) : IStringEnum<RedTeamTriageActorKind>
{
    /// <summary><c>user</c></summary>
    public static RedTeamTriageActorKind User { get; } = new("user");

    /// <summary><c>service_account</c></summary>
    public static RedTeamTriageActorKind ServiceAccount { get; } = new("service_account");

    /// <summary><c>run</c></summary>
    public static RedTeamTriageActorKind Run { get; } = new("run");

    /// <summary><c>system</c></summary>
    public static RedTeamTriageActorKind System { get; } = new("system");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "user" or "service_account" or "run" or "system";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>service_account</c></summary>
        public const string ServiceAccount = "service_account";

        /// <summary><c>run</c></summary>
        public const string Run = "run";

        /// <summary><c>system</c></summary>
        public const string System = "system";
    }

    static RedTeamTriageActorKind IStringEnum<RedTeamTriageActorKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamTriageActorKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
