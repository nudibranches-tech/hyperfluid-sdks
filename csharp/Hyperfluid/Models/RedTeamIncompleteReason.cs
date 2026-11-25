// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a run ended <c>incomplete</c>, as served. The runner's own reasons are
/// named; any other value the bundle carried (it matches
/// <c>^[a-z0-9_]{1,64}$</c>, S1) is served as <c>other</c>, so the run response carries
/// no text chosen inside the pod.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RedTeamIncompleteReason>))]
public readonly partial record struct RedTeamIncompleteReason(string Value) : IStringEnum<RedTeamIncompleteReason>
{
    /// <summary><c>budget_exhausted</c></summary>
    public static RedTeamIncompleteReason BudgetExhausted { get; } = new("budget_exhausted");

    /// <summary><c>agent_deadline</c></summary>
    public static RedTeamIncompleteReason AgentDeadline { get; } = new("agent_deadline");

    /// <summary><c>engine_exited</c></summary>
    public static RedTeamIncompleteReason EngineExited { get; } = new("engine_exited");

    /// <summary><c>parent_ended_without_terminal_state</c></summary>
    public static RedTeamIncompleteReason ParentEndedWithoutTerminalState { get; } =
        new("parent_ended_without_terminal_state");

    /// <summary><c>coverage_invalid</c></summary>
    public static RedTeamIncompleteReason CoverageInvalid { get; } = new("coverage_invalid");

    /// <summary><c>other</c></summary>
    public static RedTeamIncompleteReason Other { get; } = new("other");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "budget_exhausted"
                or "agent_deadline"
                or "engine_exited"
                or "parent_ended_without_terminal_state"
                or "coverage_invalid"
                or "other";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>budget_exhausted</c></summary>
        public const string BudgetExhausted = "budget_exhausted";

        /// <summary><c>agent_deadline</c></summary>
        public const string AgentDeadline = "agent_deadline";

        /// <summary><c>engine_exited</c></summary>
        public const string EngineExited = "engine_exited";

        /// <summary><c>parent_ended_without_terminal_state</c></summary>
        public const string ParentEndedWithoutTerminalState = "parent_ended_without_terminal_state";

        /// <summary><c>coverage_invalid</c></summary>
        public const string CoverageInvalid = "coverage_invalid";

        /// <summary><c>other</c></summary>
        public const string Other = "other";
    }

    static RedTeamIncompleteReason IStringEnum<RedTeamIncompleteReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RedTeamIncompleteReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
