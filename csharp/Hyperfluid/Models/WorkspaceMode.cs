// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WorkspaceMode>))]
public readonly partial record struct WorkspaceMode(string Value) : IStringEnum<WorkspaceMode>
{
    /// <summary><c>repository</c></summary>
    public static WorkspaceMode Repository { get; } = new("repository");

    /// <summary><c>new_worktree</c></summary>
    public static WorkspaceMode NewWorktree { get; } = new("new_worktree");

    /// <summary><c>existing_worktree</c></summary>
    public static WorkspaceMode ExistingWorktree { get; } = new("existing_worktree");

    /// <summary><c>branch</c></summary>
    public static WorkspaceMode Branch { get; } = new("branch");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "repository" or "new_worktree" or "existing_worktree" or "branch";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>repository</c></summary>
        public const string Repository = "repository";

        /// <summary><c>new_worktree</c></summary>
        public const string NewWorktree = "new_worktree";

        /// <summary><c>existing_worktree</c></summary>
        public const string ExistingWorktree = "existing_worktree";

        /// <summary><c>branch</c></summary>
        public const string Branch = "branch";
    }

    static WorkspaceMode IStringEnum<WorkspaceMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WorkspaceMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
