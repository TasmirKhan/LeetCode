# Write your MySQL query statement below
with subsUser as (
    select user_id, round(avg(activity_duration),2) as paid_avg_duration
    from UserActivity
    where activity_type = "paid"
    group by user_id
),
freeUser as (
    select user_id, round(avg(activity_duration),2) as trial_avg_duration
    from UserActivity
    where activity_type = "free_trial"
    group by user_id
)


select s.user_id, f.trial_avg_duration, s.paid_avg_duration
from subsUser s
join freeUser f on s.user_id = f.user_id
order by user_id